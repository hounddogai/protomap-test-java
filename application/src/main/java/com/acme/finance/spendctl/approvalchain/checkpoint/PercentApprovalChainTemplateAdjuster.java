package com.acme.finance.spendctl.approvalchain.checkpoint;

public record PercentApprovalChainTemplateAdjuster(double percent) implements ApprovalChainTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
