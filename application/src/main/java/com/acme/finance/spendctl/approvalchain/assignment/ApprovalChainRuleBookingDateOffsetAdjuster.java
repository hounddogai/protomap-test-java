package com.acme.finance.spendctl.approvalchain.assignment;

public record ApprovalChainRuleBookingDateOffsetAdjuster(double weight) implements ApprovalChainRuleFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(ApprovalChainRule item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
