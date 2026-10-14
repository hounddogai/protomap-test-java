package com.acme.finance.closeops.elimination.window;

public final class EliminationExceptions {
    private EliminationExceptions() {}

    /** Starts a elimination exception in status new. */
    public static EliminationException newEliminationException(String code, String name) {
        return new EliminationException(code, name, false, "", "", 0.0, EliminationExceptionStatus.NEW);
    }
}
