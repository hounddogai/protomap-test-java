package com.acme.finance.credit.limitbreach.bundle;

public final class FallbackLimitBreachCheckpoints {
    private FallbackLimitBreachCheckpoints() {}

    /** Starts a fallback limit breach checkpoint in status requested. */
    public static FallbackLimitBreachCheckpoint newFallbackLimitBreachCheckpoint(String code, String name) {
        return new FallbackLimitBreachCheckpoint(
                code,
                name,
                0,
                0,
                "",
                "",
                0,
                "",
                0.0,
                0.0,
                0,
                FallbackLimitBreachCheckpointStatus.REQUESTED);
    }
}
