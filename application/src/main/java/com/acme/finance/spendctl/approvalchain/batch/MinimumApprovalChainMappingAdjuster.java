package com.acme.finance.spendctl.approvalchain.batch;

public record MinimumApprovalChainMappingAdjuster(double minimum) implements ApprovalChainMappingModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
