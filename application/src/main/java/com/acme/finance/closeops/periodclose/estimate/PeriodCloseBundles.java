package com.acme.finance.closeops.periodclose.estimate;

import java.util.HashMap;

public final class PeriodCloseBundles {
    private PeriodCloseBundles() {}

    /** Starts a period close bundle in status idle. */
    public static PeriodCloseBundle newPeriodCloseBundle(String code, String label) {
        return new PeriodCloseBundle(
                code,
                label,
                0.0,
                new HashMap<>(),
                "",
                0,
                0.0,
                0,
                "",
                "",
                PeriodCloseBundleStatus.IDLE);
    }
}
