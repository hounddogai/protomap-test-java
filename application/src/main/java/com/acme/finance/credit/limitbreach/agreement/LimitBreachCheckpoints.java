package com.acme.finance.credit.limitbreach.agreement;

public final class LimitBreachCheckpoints {
    private LimitBreachCheckpoints() {}

    /** Starts a limit breach checkpoint in status new. */
    public static LimitBreachCheckpoint newLimitBreachCheckpoint(String code, String title) {
        return new LimitBreachCheckpoint(
                code,
                title,
                0,
                "",
                0,
                false,
                0.0,
                "",
                "",
                0.0,
                LimitBreachCheckpointStatus.NEW);
    }
}
