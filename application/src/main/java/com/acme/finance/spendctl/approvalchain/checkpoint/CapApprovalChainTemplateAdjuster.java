package com.acme.finance.spendctl.approvalchain.checkpoint;

public record CapApprovalChainTemplateAdjuster(double cap) implements ApprovalChainTemplateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ApprovalChainTemplate item, double value) {
        return Math.min(value, cap);
    }
}
