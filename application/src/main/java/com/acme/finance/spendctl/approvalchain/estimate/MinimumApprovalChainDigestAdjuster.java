package com.acme.finance.spendctl.approvalchain.estimate;

public record MinimumApprovalChainDigestAdjuster(double minimum) implements ApprovalChainDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
