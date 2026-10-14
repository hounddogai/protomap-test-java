package com.acme.finance.spendctl.approvalchain.recorditem;

public record MinimumApprovalChainRecordAdjuster(double minimum) implements ApprovalChainRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
