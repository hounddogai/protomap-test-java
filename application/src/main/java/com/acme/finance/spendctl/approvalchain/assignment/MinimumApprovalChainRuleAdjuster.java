package com.acme.finance.spendctl.approvalchain.assignment;

public record MinimumApprovalChainRuleAdjuster(double minimum) implements ApprovalChainRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
