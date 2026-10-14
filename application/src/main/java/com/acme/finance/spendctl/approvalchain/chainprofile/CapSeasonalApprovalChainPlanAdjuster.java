package com.acme.finance.spendctl.approvalchain.chainprofile;

public record CapSeasonalApprovalChainPlanAdjuster(double cap) implements SeasonalApprovalChainPlanAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalApprovalChainPlan item, double value) {
        return Math.min(value, cap);
    }
}
