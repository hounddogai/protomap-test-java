package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;

public final class PeriodClosePolicies {
    private PeriodClosePolicies() {}

    /** Starts a period close policy in status open. */
    public static PeriodClosePolicy newPeriodClosePolicy(String code, String label) {
        return new PeriodClosePolicy(code, label, new ArrayList<>(), 0, 0, false, PeriodClosePolicyStatus.OPEN);
    }
}
