package com.acme.finance.investor.fund.snapshot;

public final class LegacyFundTargets {
    private LegacyFundTargets() {}

    /** Starts a legacy fund target in status new. */
    public static LegacyFundTarget newLegacyFundTarget(String code, String label) {
        return new LegacyFundTarget(code, label, 0.0, 0.0, 0.0, LegacyFundTargetStatus.NEW);
    }
}
