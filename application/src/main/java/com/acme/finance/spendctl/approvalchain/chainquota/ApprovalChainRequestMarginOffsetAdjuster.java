package com.acme.finance.spendctl.approvalchain.chainquota;

public record ApprovalChainRequestMarginOffsetAdjuster(double weight) implements ApprovalChainRequestFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainRequest item, double value) {
        return value + item.getMargin() * weight;
    }
}
