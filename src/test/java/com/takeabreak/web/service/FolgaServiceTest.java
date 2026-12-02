package com.takeabreak.web.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.takeabreak.web.model.Funcionario;
import com.takeabreak.web.repository.FolgaRepository;
import com.takeabreak.web.repository.FuncionarioRepository;

@ExtendWith(MockitoExtension.class)
class FolgaServiceTest {

    @Mock
    private FolgaRepository folgaRepository;

    @Mock
    private FuncionarioRepository funcionarioRepository;

    @InjectMocks
    private FolgaService folgaService;

    @Test
    void aprovaFeriasSemDataAdmissaoQuandoDentroDoLimiteAnual() {
        Long funcionarioId = 1L;
        Funcionario funcionario = new Funcionario(
                funcionarioId, "Ana", "ana@example.com", "", "suporte aos utilizadores", 1,
                "FUNCIONARIO", null, null, null, null, null, null, null);
        LocalDate dataPedido = LocalDate.now();
        LocalDate dataInicio = LocalDate.of(2027, 2, 3);
        LocalDate dataFim = LocalDate.of(2027, 3, 6);

        when(funcionarioRepository.findById(funcionarioId)).thenReturn(Optional.of(funcionario));
        when(folgaRepository.contarAusenciasAprovadosCualquerFuncionario(dataInicio, dataFim)).thenReturn(0L);
        when(folgaRepository.listarFeriasAprovadas(funcionarioId, 2027)).thenReturn(List.of());

        folgaService.criarPedido(funcionarioId, dataPedido, dataInicio, dataFim, "Férias");

        verify(folgaRepository).criarPedido(
                eq(funcionarioId), eq(dataPedido), eq(dataInicio), eq(dataFim), eq("Férias"), eq("APROVADA"), any());
    }
}