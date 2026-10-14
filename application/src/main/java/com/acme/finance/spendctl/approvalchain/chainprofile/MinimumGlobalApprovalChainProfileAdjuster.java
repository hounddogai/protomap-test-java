package com.acme.finance.spendctl.approvalchain.chainprofile;

public record MinimumGlobalApprovalChainProfileAdjuster(double minimum) implements GlobalApprovalChainProfileAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalApprovalChainProfile item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
