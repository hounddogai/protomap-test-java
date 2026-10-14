package com.acme.finance.spendctl.approvalchain.checkpoint;

public record ApprovalChainTemplateMarginOffsetAdjuster(double weight) implements ApprovalChainTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainTemplate item, double value) {
        return value + item.getMargin() * weight;
    }
}
