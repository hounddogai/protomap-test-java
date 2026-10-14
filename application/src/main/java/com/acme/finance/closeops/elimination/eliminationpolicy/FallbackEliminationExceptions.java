package com.acme.finance.closeops.elimination.eliminationpolicy;

public final class FallbackEliminationExceptions {
    private FallbackEliminationExceptions() {}

    /** Starts a fallback elimination exception in status open. */
    public static FallbackEliminationException newFallbackEliminationException(String code, String label) {
        return new FallbackEliminationException(
                code,
                label,
                "",
                "",
                0,
                "",
                "",
                0,
                0,
                0,
                0,
                FallbackEliminationExceptionStatus.OPEN);
    }
}
