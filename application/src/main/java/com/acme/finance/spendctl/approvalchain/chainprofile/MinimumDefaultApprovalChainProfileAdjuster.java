package com.acme.finance.spendctl.approvalchain.chainprofile;

public record MinimumDefaultApprovalChainProfileAdjuster(
        double minimum) implements DefaultApprovalChainProfileModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultApprovalChainProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
