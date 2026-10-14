package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;

public final class PeriodCloseTiers {
    private PeriodCloseTiers() {}

    /** Starts a period close tier in status proposed. */
    public static PeriodCloseTier newPeriodCloseTier(String code, String title) {
        return new PeriodCloseTier(code, title, new ArrayList<>(), "", "", "", 0, PeriodCloseTierStatus.PROPOSED);
    }
}
