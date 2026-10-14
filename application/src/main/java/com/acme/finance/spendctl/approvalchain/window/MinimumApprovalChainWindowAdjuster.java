package com.acme.finance.spendctl.approvalchain.window;

public record MinimumApprovalChainWindowAdjuster(double minimum) implements ApprovalChainWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
