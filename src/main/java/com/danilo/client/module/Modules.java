package com.danilo.client.module;

import net.minecraft.item.Item;
import net.minecraft.item.Items;

import java.util.ArrayList;
import java.util.List;

public class Modules {
    public static final List<Module> ALL = new ArrayList<>();

    public static final Module VIEWMODEL = reg(new Module("viewmodel", "Viewmodel", "PvP", Items.TRIDENT, true)
            .add(Setting.num("x", "Posicao X", 0, -1.5, 1.5, 0.05))
            .add(Setting.num("y", "Posicao Y", 0, -1.5, 1.5, 0.05))
            .add(Setting.num("z", "Posicao Z", 0, -1.5, 1.5, 0.05))
            .add(Setting.num("escala", "Tamanho", 1, 0.2, 2, 0.05))
            .add(Setting.num("rx", "Rotacao X", 0, -180, 180, 1))
            .add(Setting.num("ry", "Rotacao Y", 0, -180, 180, 1))
            .add(Setting.num("rz", "Rotacao Z", 0, -180, 180, 1))
            .add(Setting.bool("esquerda", "Aplicar na mao esquerda", true)));

    public static final Module HEALTH = reg(new Module("vida", "Vida do Jogador", "HUD", Items.ENCHANTED_GOLDEN_APPLE, true)
            .add(Setting.num("largura", "Largura", 50, 20, 120, 1))
            .add(Setting.num("altura", "Altura", 10, 5, 20, 1))
            .add(Setting.num("escala", "Tamanho", 1, 0.5, 3, 0.1))
            .add(Setting.num("offset", "Altura acima da cabeca", 0.35, 0, 1.5, 0.05))
            .add(Setting.num("fundo", "Fundo (transparencia)", 50, 0, 255, 5))
            .add(Setting.num("distancia", "Distancia maxima", 64, 8, 128, 4))
            .add(Setting.bool("numero", "Mostrar numero", true))
            .add(Setting.bool("contorno", "Contorno branco no numero", true))
            .add(Setting.bool("rastro_dano", "Rastro de dano", true))
            .add(Setting.bool("cor_dinamica", "Cor muda com a vida", false))
            .add(Setting.bool("segmentos", "Divisorias (a cada 2 de vida)", true))
            .add(Setting.bool("icone", "Coracao ao lado", true))
            .add(Setting.bool("estados", "Cor para veneno, wither e gelo", true))
            .add(Setting.bool("absorcao", "Mostrar absorcao (dourado)", true))
            .add(Setting.bool("paredes", "Ver pelas paredes", true)));

    public static final Module HITBOX = reg(new Module("hitbox", "Hitbox", "PvP", Items.SHULKER_BOX, false)
            .add(Setting.num("grossura", "Grossura da linha", 3, 1, 10, 1))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 255, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.num("a", "Opacidade", 255, 30, 255, 5))
            .add(Setting.bool("todos", "Mostrar em mobs tambem", false))
            .add(Setting.bool("paredes", "Ver pelas paredes", true)));

    // ---------- HUD ----------
    public static final Module FPS = reg(hud("fps", "FPS", Items.LIGHTNING_ROD, 1, 1, true));
    public static final Module CPS = reg(hud("cps", "CPS", Items.SLIME_BALL, 1, 5.5, true));
    public static final Module PING = reg(hud("ping", "Ping", Items.SCULK_SENSOR, 1, 10, true));
    public static final Module COORDS = reg(hud("coords", "Coordenadas", Items.RECOVERY_COMPASS, 1, 14.5, false));
    public static final Module CLOCK = reg(hud("relogio", "Relogio", Items.CLOCK, 1, 19, false));
    public static final Module ARMOR = reg(hud("armadura", "Armadura", Items.SHIELD, 1, 30, true));
    public static final Module EFFECTS = reg(hud("efeitos", "Efeitos de pocao", Items.DRAGON_BREATH, 82, 2, false));
    public static final Module KEYS = reg(hud("keys", "Keystrokes", Items.TRIPWIRE_HOOK, 1, 58, false));
    public static final Module ITEMS = reg(hud("itens", "Contador de itens", Items.ENDER_CHEST, 92, 30, false)
            .add(Setting.bool("totem", "Totem", true))
            .add(Setting.bool("gapple", "Maca dourada", true))
            .add(Setting.bool("perola", "Perola", true))
            .add(Setting.bool("pocao", "Pocao arremessavel", true))
            .add(Setting.bool("cristal", "Cristal", false)));

    public static final Module SPEED = reg(hud("velocidade", "Velocidade", Items.SUGAR, 1, 23.5, false));
    public static final Module RAM = reg(hud("ram", "Memoria (RAM)", Items.COMPARATOR, 1, 28, false));
    public static final Module HELD = reg(hud("itemmao", "Item na mao", Items.IRON_PICKAXE, 40, 90, false));
    public static final Module GAMETIME = reg(hud("horajogo", "Hora do jogo", Items.SUNFLOWER, 1, 32.5, false));
    public static final Module SERVER = reg(hud("servidor", "Servidor", Items.NAME_TAG, 1, 37, false));

    // ---------- PvP ----------
    public static final Module CROSSHAIR = reg(new Module("mira", "Mira", "PvP", Items.TARGET, false)
            .add(Setting.num("tamanho", "Tamanho", 6, 1, 20, 1))
            .add(Setting.num("espaco", "Espaco no meio", 3, 0, 10, 1))
            .add(Setting.num("grossura", "Grossura", 1, 1, 4, 1))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 255, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.bool("ponto", "Ponto no centro", true))
            .add(Setting.bool("contorno", "Contorno preto", true)));

    public static final Module SPRINT = reg(new Module("sprint", "Sprint automatico", "PvP", Items.RABBIT_FOOT, false));

    public static final Module ZOOM = reg(new Module("zoom", "Zoom (tecla C)", "PvP", Items.ENDER_EYE, true)
            .add(Setting.num("fator", "Forca do zoom", 4, 1.5, 10, 0.5)));

    public static final Module LOWFIRE = reg(new Module("fogobaixo", "Fogo baixo", "PvP", Items.FIRE_CHARGE, true)
            .add(Setting.num("baixar", "Quanto baixar", 0.3, 0.05, 0.6, 0.05)));

    public static final Module NOHURT = reg(new Module("semtremor", "Sem tremor de dano", "PvP", Items.CHAINMAIL_HELMET, false));
    public static final Module NOBOB = reg(new Module("sembalanco", "Sem balanco ao andar", "PvP", Items.FEATHER, false));

    // ---------- Cosmetics ----------
    public static final Module HALO = reg(new Module("aureola", "Aureola", "Cosmetics", Items.NETHER_STAR, false)
            .add(Setting.num("raio", "Tamanho", 0.28, 0.15, 0.7, 0.01))
            .add(Setting.num("altura", "Altura", 0.3, 0.05, 1, 0.05))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 200, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 40, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", false))
            .add(Setting.bool("outros", "Mostrar nos outros jogadores", false)));

    public static final Module WINGS = reg(new Module("asas", "Asas", "Cosmetics", Items.PHANTOM_MEMBRANE, false)
            .add(Setting.num("tamanho", "Tamanho", 1, 0.5, 2.5, 0.1))
            .add(Setting.num("batida", "Velocidade das asas", 3, 0, 10, 0.5))
            .add(Setting.num("r", "Cor: vermelho", 120, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 200, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", false))
            .add(Setting.bool("outros", "Mostrar nos outros jogadores", false)));

    public static final Module CROWN = reg(new Module("coroa", "Coroa", "Cosmetics", Items.GOLDEN_HELMET, false)
            .add(Setting.num("tamanho", "Tamanho", 1, 0.5, 2, 0.1))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 200, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 40, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", false))
            .add(Setting.bool("outros", "Mostrar nos outros jogadores", false)));

    public static final Module AURA = reg(new Module("aura", "Aura no chao", "Cosmetics", Items.BEACON, true)
            .add(Setting.num("raio", "Tamanho", 1, 0.5, 3, 0.1))
            .add(Setting.num("aneis", "Aneis", 2, 1, 4, 1))
            .add(Setting.num("vel", "Velocidade", 1, 0.2, 4, 0.1))
            .add(Setting.num("r", "Cor: vermelho", 140, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 90, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", true))
            .add(Setting.bool("outros", "Mostrar nos outros jogadores", false)));

    public static final Module ORBS = reg(new Module("orbes", "Orbes girando", "Cosmetics", Items.HEART_OF_THE_SEA, true)
            .add(Setting.num("qtd", "Quantidade", 3, 1, 8, 1))
            .add(Setting.num("raio", "Distancia", 0.9, 0.5, 2, 0.05))
            .add(Setting.num("vel", "Velocidade", 1.5, 0.2, 5, 0.1))
            .add(Setting.num("tamanho", "Tamanho", 1, 0.5, 2.5, 0.1))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 120, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", true))
            .add(Setting.bool("outros", "Mostrar nos outros jogadores", false)));

    public static final Module RIBBON = reg(new Module("fita", "Rastro arco-iris", "Cosmetics", Items.FIREWORK_STAR, false)
            .add(Setting.num("tamanho", "Comprimento", 30, 10, 80, 1))
            .add(Setting.num("altura", "Largura da fita", 0.5, 0.1, 1.2, 0.05))
            .add(Setting.num("r", "Cor: vermelho", 255, 0, 255, 5))
            .add(Setting.num("g", "Cor: verde", 255, 0, 255, 5))
            .add(Setting.num("b", "Cor: azul", 255, 0, 255, 5))
            .add(Setting.bool("arco", "Cor arco-iris", true)));

    public static final Module TRAIL = reg(new Module("rastro", "Rastro (particulas)", "Cosmetics", Items.ELYTRA, false)
            .add(Setting.num("tipo", "Tipo", 0, 0, 7, 1)
                    .labels("Fogo", "Brilho", "Coracao", "Fogo azul", "Notas", "Nuvem", "Critico", "Dragao"))
            .add(Setting.num("qtd", "Quantidade", 3, 1, 10, 1))
            .add(Setting.num("altura", "Altura", 0.1, 0, 1.8, 0.1)));

    public static final Module SPARKLES = reg(new Module("brilhos", "Brilhos", "Cosmetics", Items.AMETHYST_SHARD, true)
            .add(Setting.num("tipo", "Tipo", 0, 0, 5, 1)
                    .labels("Brilho", "Verde", "Encantado", "Glow", "Faisca", "Cera"))
            .add(Setting.num("qtd", "Quantidade", 4, 1, 12, 1)));

    public static final Module WEATHER = reg(new Module("clima", "Clima de particulas", "Cosmetics", Items.SNOWBALL, false)
            .add(Setting.num("tipo", "Tipo", 0, 0, 3, 1).labels("Neve", "Folhas de cerejeira", "Cinzas", "Esporos"))
            .add(Setting.num("densidade", "Quantidade", 3, 1, 10, 1))
            .add(Setting.num("raio", "Area", 8, 3, 16, 1)));

    public static final Module TIME = reg(new Module("hora", "Hora do dia", "Cosmetics", Items.DAYLIGHT_DETECTOR, false)
            .add(Setting.num("periodo", "Periodo", 0, 0, 5, 1)
                    .labels("Dia", "Meio-dia", "Por do sol", "Noite", "Meia-noite", "Amanhecer")));

    public static final Module MENUBG = reg(new Module("fundo", "Fundo do Menu", "Cosmetics", Items.GLOW_ITEM_FRAME, true)
            .add(Setting.num("escuro", "Escurecimento da foto", 35, 0, 80, 5))
            .add(Setting.num("vidro", "Transparencia do painel", 75, 30, 100, 5)));

    public static final long[] TIME_VALUES = {1000, 6000, 12500, 14000, 18000, 23000};

    private static Module hud(String id, String name, Item icon, double x, double y, boolean enabled) {
        return new Module(id, name, "HUD", icon, enabled)
                .add(Setting.num("x", "Posicao horizontal (%)", x, 0, 100, 0.5))
                .add(Setting.num("y", "Posicao vertical (%)", y, 0, 100, 0.5))
                .add(Setting.num("escala", "Tamanho", 1, 0.5, 2.5, 0.1))
                .add(Setting.bool("fundo", "Fundo escuro", true));
    }

    private static Module reg(Module m) { ALL.add(m); return m; }
}
