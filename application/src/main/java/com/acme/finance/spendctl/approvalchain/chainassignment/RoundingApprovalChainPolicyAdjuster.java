package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainPolicyAdjuster(double step) implements ApprovalChainPolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
