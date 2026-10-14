package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainDigestAdjuster(double step) implements ApprovalChainDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
