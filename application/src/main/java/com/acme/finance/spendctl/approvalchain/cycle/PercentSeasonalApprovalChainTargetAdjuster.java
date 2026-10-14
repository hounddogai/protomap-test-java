package com.acme.finance.spendctl.approvalchain.cycle;

public record PercentSeasonalApprovalChainTargetAdjuster(double percent) implements SeasonalApprovalChainTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalApprovalChainTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
