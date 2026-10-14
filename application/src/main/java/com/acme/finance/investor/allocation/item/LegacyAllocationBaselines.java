package com.acme.finance.investor.allocation.item;

public final class LegacyAllocationBaselines {
    private LegacyAllocationBaselines() {}

    /** Starts a legacy allocation baseline in status idle. */
    public static LegacyAllocationBaseline newLegacyAllocationBaseline(String code, String name) {
        return new LegacyAllocationBaseline(code, name, 0, "", 0, "", "", "", 0.0, LegacyAllocationBaselineStatus.IDLE);
    }
}
