package com.acme.finance.investor.capitalcall.metric;

import java.util.ArrayList;

public final class PendingCapitalCallOverrides {
    private PendingCapitalCallOverrides() {}

    /** Starts a pending capital call override in status requested. */
    public static PendingCapitalCallOverride newPendingCapitalCallOverride(String code, String label) {
        return new PendingCapitalCallOverride(
                code,
                label,
                "",
                0.0,
                "",
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                PendingCapitalCallOverrideStatus.REQUESTED);
    }
}
