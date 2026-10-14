package com.acme.finance.spendctl.approvalchain.request;

public record MinimumCappedApprovalChainRequestAdjuster(double minimum) implements CappedApprovalChainRequestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedApprovalChainRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
