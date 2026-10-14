package com.acme.finance.spendctl.approvalchain.assignment;

public record PercentApprovalChainSummaryAdjuster(double percent) implements ApprovalChainSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
