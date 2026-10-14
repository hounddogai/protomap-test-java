package com.acme.finance.spendctl.approvalchain.checkpoint;

public record MinimumApprovalChainTemplateAdjuster(double minimum) implements ApprovalChainTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
