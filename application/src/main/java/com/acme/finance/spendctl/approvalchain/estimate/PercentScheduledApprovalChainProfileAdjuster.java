package com.acme.finance.spendctl.approvalchain.estimate;

public record PercentScheduledApprovalChainProfileAdjuster(
        double percent) implements ScheduledApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledApprovalChainProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
