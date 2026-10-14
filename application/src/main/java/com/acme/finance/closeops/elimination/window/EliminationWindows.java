package com.acme.finance.closeops.elimination.window;

public final class EliminationWindows {
    private EliminationWindows() {}

    /** Starts a elimination window in status open. */
    public static EliminationWindow newEliminationWindow(String code, String name) {
        return new EliminationWindow(code, name, 0.0, "", "", false, "", EliminationWindowStatus.OPEN);
    }
}
