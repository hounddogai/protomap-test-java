package com.acme.finance.spendctl.approvalchain.recorditem;

public record ApprovalChainRecordApprovalLimitOffsetAdjuster(double weight) implements ApprovalChainRecordStep {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainRecord item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
