package com.acme.finance.investor.fund.assignment;

public final class FundPlans {
    private FundPlans() {}

    /** Starts a fund plan in status proposed. */
    public static FundPlan newFundPlan(String code, String label) {
        return new FundPlan(code, label, "", "", "", 0, FundPlanStatus.PROPOSED);
    }
}
