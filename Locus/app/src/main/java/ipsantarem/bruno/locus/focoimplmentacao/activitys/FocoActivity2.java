package ipsantarem.bruno.locus.focoimplmentacao.activitys;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import ipsantarem.bruno.locus.R;

public class FocoActivity2 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.fragment_focus_sessao);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    /*
     * 01. Receber a configuração da sessão
     * Receber da Activity anterior os minutos de foco, os minutos de pausa,
     * o número total de Pomodoros (blocos de foco), as tarefas com subtarefas
     * e os packageName das aplicações selecionadas para bloqueio.
     * Inicializar o Pomodoro atual como 1. Manter estes dados na sessão e não
     * nas Views, porque os ecrãs serão atualizados durante a mesma Activity.
     *
     * A classe ValoresPomodoro fornece a configuração inicial; não guarda Views
     * nem é responsável por atualizar diretamente o ecrã.
     *
     * 02. Mostrar a revisão da sessão
     * Apresentar fragment_focus_sessao.xml com os tempos, o número total de
     * Pomodoros, as aplicações selecionadas e a checklist recebida.
     *
     * 03. Verificar o serviço de acessibilidade
     * Quando a pessoa tocar em Começar pomodoro, verificar se o
     * AccessibilityService está ativado nas Definições. Se não estiver,
     * explicar como o ativar e não iniciar o bloqueio.
     *
     * 04. Iniciar um bloco de foco
     * Definir a fase atual como FOCO e iniciar o temporizador com os minutos
     * de foco configurados.
     * Mostrar fragment_focus_a_decorrer.xml na mesma Activity e preencher o
     * título, o número do Pomodoro atual, o temporizador e a checklist.
     * Comunicar ao AccessibilityService que a sessão está na fase de foco.
     *
     * 05. Atualizar o temporizador e o bloqueio
     * A contagem decrescente pertence à lógica da sessão, não às TextViews.
     * A Activity apresenta o tempo e o progresso atualizados.
     * O AccessibilityService observa os eventos, compara o packageName da
     * aplicação visível com as aplicações selecionadas e apresenta o overlay
     * conforme a sessão e a fase atuais.
     *
     * 06. Quando termina um bloco de foco
     * Parar o temporizador de foco e definir a fase como FOCO_CONCLUIDO.
     * Manter as subtarefas concluídas marcadas e as pendentes na checklist.
     * Mostrar fragment_focus_fim.xml com o número do Pomodoro concluído,
     * as tarefas que passam para o próximo Pomodoro e o botão Adicionar tarefas.
     * As tarefas adicionadas são colocadas na checklist da mesma sessão.
     *
     * Se ainda houver Pomodoros por fazer, mostrar Iniciar pausa com os minutos
     * configurados e permitir também terminar a sessão.
     * Se este foi o último Pomodoro, não iniciar outra pausa: mostrar que a
     * sessão terminou e permitir fechar a Activity.
     *
     * 07. Iniciar e terminar a pausa
     * Ao tocar em Iniciar pausa, definir a fase como PAUSA, comunicar a nova
     * fase ao AccessibilityService e mostrar fragment_focus_pausa.xml.
     * Iniciar o temporizador decrescente com os minutos de pausa configurados.
     *
     * Quando a pausa chegar a zero, avançar para o Pomodoro seguinte, definir
     * a fase como FOCO e voltar a mostrar fragment_focus_a_decorrer.xml com a
     * checklist atualizada. As tarefas pendentes e as tarefas novas mantêm-se.
     *
     * 08. Terminar a sessão
     * Se a pessoa terminar a sessão antes do fim, ou depois do último Pomodoro,
     * parar o temporizador, informar o AccessibilityService para remover o
     * overlay e fechar esta Activity.
     */
}