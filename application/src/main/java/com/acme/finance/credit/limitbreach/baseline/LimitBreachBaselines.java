package com.acme.finance.credit.limitbreach.baseline;

public final class LimitBreachBaselines {
    private LimitBreachBaselines() {}

    /** Starts a limit breach baseline in status created. */
    public static LimitBreachBaseline newLimitBreachBaseline(String code, String name) {
        return new LimitBreachBaseline(
                code,
                name,
                "",
                0.0,
                0,
                0,
                0,
                0.0,
                0,
                0.0,
                false,
                LimitBreachBaselineStatus.CREATED);
    }
}
