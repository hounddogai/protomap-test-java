package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

public final class LimitBreachTiers {
    private LimitBreachTiers() {}

    /** Starts a limit breach tier in status draft. */
    public static LimitBreachTier newLimitBreachTier(String code, String name) {
        return new LimitBreachTier(code, name, 0, 0.0, "", 0, 0.0, "", LimitBreachTierStatus.DRAFT);
    }
}
