package com.acme.finance.spendctl.approvalchain.estimate;

public record PercentApprovalChainDigestAdjuster(double percent) implements ApprovalChainDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
