package com.acme.finance.spendctl.approvalchain.assignment;

public record ApprovalChainNoticeExposureOffsetAdjuster(double weight) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        return value + item.getExposure() * weight;
    }
}
