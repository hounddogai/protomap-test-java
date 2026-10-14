package com.acme.finance.spendctl.approvalchain.chainprofile;

public record PercentSeasonalApprovalChainPlanAdjuster(double percent) implements SeasonalApprovalChainPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalApprovalChainPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
