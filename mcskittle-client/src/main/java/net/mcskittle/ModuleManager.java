package net.mcskittle;

import java.util.List;

public final class ModuleManager {
    public static final Module WATERMARK  = new Module("Watermark", true);
    public static final Module FPS        = new Module("FPS", true);
    public static final Module CPS        = new Module("CPS", true);
    public static final Module COORDS     = new Module("Coords", true);
    public static final Module KEYSTROKES = new Module("Keystrokes", true);
    public static final Module MODLIST    = new Module("Module List", true);

    public static final List<Module> ALL =
        List.of(WATERMARK, FPS, CPS, COORDS, KEYSTROKES, MODLIST);

    private ModuleManager() {}
}
