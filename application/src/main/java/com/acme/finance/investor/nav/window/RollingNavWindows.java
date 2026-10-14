package com.acme.finance.investor.nav.window;

import java.util.ArrayList;

public final class RollingNavWindows {
    private RollingNavWindows() {}

    /** Starts a rolling nav window in status created. */
    public static RollingNavWindow newRollingNavWindow(String code, String title) {
        return new RollingNavWindow(code, title, 0, new ArrayList<>(), false, 0, "", RollingNavWindowStatus.CREATED);
    }
}
