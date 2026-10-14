package com.acme.finance.investor.fund.target;

public final class FundTargets {
    private FundTargets() {}

    /** Starts a fund target in status idle. */
    public static FundTarget newFundTarget(String code, String label) {
        return new FundTarget(code, label, 0, 0.0, 0.0, "", false, 0, "", 0, "", FundTargetStatus.IDLE);
    }
}
