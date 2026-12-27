package me.decce.transformingbase.core;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@SuppressWarnings({"FieldMayBeFinal", "FieldCanBeLocal", "unused"})
public class ProgressPeekConfig {
    @Comment("Specifies whether to enable the mod")
    public boolean enabled = true;
    @Comment("Specifies whether to make the taskbar icon flash on load complete")
    public boolean allowWindowFlashing = true;
    @Comment("Specifies whether to enable the mod on Windows")
    @Key("windows.enabled")
    public boolean windowsEnabled = true;
    @Comment("Specifies whether to enable the mod on Linux")
    @Key("linux.enabled")
    public boolean linuxEnabled = true;
    @Comment("Specifies the app id and window class name")
    @Key("linux.app_id")
    public String linuxAppId = "";
    @Comment("Specifies the prefix for the app name when generating the desktop file. Note that this changes the Name property in the desktop file, not the name of the file itself.\n" +
            "The final app name will be this option concatenated with the PID.")
    @Key("linux.desktop_file_name")
    public String linuxAppName = "";
    @Comment("When enabled, explicitly flush dbus connection when sending message")
    @Key("linux.explicit_flush")
    public boolean linuxExplicitFlush = false;

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Comment {
        String value();
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.FIELD)
    public @interface Key {
        String value();
    }
}
