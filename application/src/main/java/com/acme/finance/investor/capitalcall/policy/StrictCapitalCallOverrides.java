package com.acme.finance.investor.capitalcall.policy;

public final class StrictCapitalCallOverrides {
    private StrictCapitalCallOverrides() {}

    /** Starts a strict capital call override in status idle. */
    public static StrictCapitalCallOverride newStrictCapitalCallOverride(String code, String label) {
        return new StrictCapitalCallOverride(
                code,
                label,
                "",
                0,
                0.0,
                false,
                "",
                false,
                0,
                0.0,
                StrictCapitalCallOverrideStatus.IDLE);
    }
}
