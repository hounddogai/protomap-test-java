package com.acme.finance.spendctl.approvalchain.chainprofile;

public final class SeasonalApprovalChainPlans {
    private SeasonalApprovalChainPlans() {}

    /** Starts a seasonal approval chain plan in status proposed. */
    public static SeasonalApprovalChainPlan newSeasonalApprovalChainPlan(String code, String name) {
        return new SeasonalApprovalChainPlan(
                code,
                name,
                0,
                0.0,
                0,
                "",
                0.0,
                "",
                0.0,
                "",
                false,
                SeasonalApprovalChainPlanStatus.PROPOSED);
    }
}
