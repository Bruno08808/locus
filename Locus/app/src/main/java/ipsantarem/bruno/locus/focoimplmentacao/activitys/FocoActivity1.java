package ipsantarem.bruno.locus.focoimplmentacao.activitys;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import ipsantarem.bruno.locus.R;

public class FocoActivity1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.fragment_focus_preparar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.layoutFoco1), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
     // 01 - Configuração do temporizador em FocoActivity1
}
/*
 * 01 - Configuração do temporizador em FocoActivity1
 *
 * 1. Estado inicial
 * Ao abrir a página, iniciar com o preset selecionado por omissão, por
 * exemplo, foco de 25 minutos e pausa de 5 minutos. Guardar esses valores
 * em variáveis, juntamente com o número de ciclos. O número inicial de
 * ciclos e a pausa associada ao preset de 90 minutos ainda precisam de
 * ser definidos.
 *
 * 2. Escolher um preset
 * Ao escolher 25/5, 50/10 ou 90 minutos, atualizar as variáveis de foco e
 * pausa para os valores desse preset. Depois, atualizar as respetivas
 * TextViews para mostrar os valores atuais.
 *
 * 3. Bloquear os ajustes num preset
 * Enquanto um preset estiver selecionado, os botões + e - não alteram os
 * tempos. Os chips dos presets continuam disponíveis para a pessoa poder
 * mudar de escolha.
 *
 * Ao selecionar um preset, mostrar um Toast a informar que os tempos
 * personalizados estão em Livre. Manter também um aviso visível sobre a
 * área dos ajustes, por exemplo: "Para personalizar os tempos, seleciona
 * Livre".
 *
 * O overlay cobre apenas a área de ajuste do foco e da pausa. Não cobre
 * os chips dos presets nem o chip Livre. Para garantir que os botões + e
 * - não recebem toques, deixa-os desativados enquanto o overlay estiver
 * visível.
 *
 * 4. Escolher Livre
 * Ao selecionar Livre, remover o overlay e ativar os botões de ajuste.
 * Manter os tempos do preset que estava selecionado para a pessoa começar
 * a personalizá-los a partir desses valores.
 *
 * 5. Ajustar foco e pausa
 * Em modo Livre, + e - alteram apenas o valor correspondente: os
 * controlos do foco alteram o foco, e os da pausa alteram a pausa. Depois
 * de cada alteração, atualizar a TextView correspondente.
 *
 * Antes de programar, definir o passo de cada toque - por exemplo, um ou
 * cinco minutos - e o limite mínimo para os tempos.
 *
 * 6. Número de ciclos
 * Guardar o número de ciclos numa variável separada dos tempos de foco e
 * pausa. Esse valor determina quantas vezes a sessão repete o ciclo
 * foco/pausa. Definir também o valor inicial e impedir que desça abaixo
 * do mínimo escolhido.
 *
 * 7. Variáveis e apresentação
 * As variáveis são a fonte dos valores que a sessão vai usar. As
 * TextViews mostram esses valores; não devem ser a fonte a partir da
 * qual a Activity recupera a configuração. O tools:text do XML é apenas
 * texto de pré-visualização no Android Studio.
 *
 * 8. Iniciar a sessão
 * Quando a pessoa tocar em Iniciar sessão, passar para a Activity da
 * sessão os minutos de foco, os minutos de pausa e o número de ciclos,
 * usando os valores das variáveis.
 *
 * 9. Ordem de inicialização
 * Em onCreate, associar os elementos do XML, definir o estado inicial,
 * atualizar as TextViews e o estado dos controlos e, por fim, configurar
 * as ações dos chips e botões. Assim, a interface começa coerente com o
 * preset selecionado.
 *
 * 10. Classe ValoresPomodoro e métodos
 * A classe ValoresPomodoro guarda os minutos de foco e de pausa e contém
 * métodos para selecionar um preset ou definir valores personalizados.
 * Os botões pertencem à interface da Activity: o listener de cada botão
 * chama o método correspondente. Depois de o método atualizar os valores,
 * a Activity lê o estado atualizado e refresca as TextViews e o overlay.
 * A classe ValoresPomodoro não deve conhecer nem guardar Views
 * ------------------------------------------------------------------------
 * 02. Apps a bloquear
 * 1. Descobrir e adicionar aplicações
 * - Consultar as aplicações instaladas através do PackageManager. Este fornece
 *   dados como o nome visível, o ícone e o packageName, mas não desenha a lista.
 * - Apresentar as aplicações disponíveis para adicionar ao Locus numa janela
 *   sobre a página de preparação do foco.
 * - Quando o utilizador escolher uma aplicação, adicioná-la ao RecyclerView da
 *   página de preparação e guardá-la na base de dados com o nome visível, o
 *   ícone, o packageName e um booleano que indica se está selecionada para
 *   bloqueio (true ou false).
 * - Uma aplicação recém-adicionada começa com o booleano a true e o seletor
 *   ligado.
 * - So as aplicações ativas para bloqueio passam a activity seguinte que sera a de
 * ante de a sessão comecar ai vao ser criadas as funcoes para bloquar as aplicações
 * ------------------------------------------------------------------------
 * 03 - Checklist
 *
 * Existem dois fluxos para adicionar uma tarefa à checklist do Pomodoro.
 *
 * 1. Iniciar a partir da área Tarefas
 * Ao criar ou editar uma tarefa na área Tarefas, a pessoa pode escolher a ação
 * para guardar e começar a focar. A tarefa e as respetivas subtarefas são então
 * encaminhadas para o fluxo do Pomodoro.
 *
 * 2. Criar uma tarefa manualmente no Pomodoro
 * No ecrã de preparação, ao tocar em Adicionar tarefa, abrir uma janela modal
 * (bottom sheet) sobre o ecrã atual, com campos para o título da tarefa e para
 * adicionar subtarefas.
 * Depois de guardar, apresentar o título e a contagem de subtarefas no ecrã de
 * preparação. A lista completa de subtarefas aparece na página seguinte.
 *
 */