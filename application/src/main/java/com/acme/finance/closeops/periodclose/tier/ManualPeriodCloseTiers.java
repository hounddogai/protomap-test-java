package com.acme.finance.closeops.periodclose.tier;

public final class ManualPeriodCloseTiers {
    private ManualPeriodCloseTiers() {}

    /** Starts a manual period close tier in status requested. */
    public static ManualPeriodCloseTier newManualPeriodCloseTier(String code, String name) {
        return new ManualPeriodCloseTier(code, name, 0.0, 0, 0, 0, 0, 0.0, 0.0, ManualPeriodCloseTierStatus.REQUESTED);
    }
}
