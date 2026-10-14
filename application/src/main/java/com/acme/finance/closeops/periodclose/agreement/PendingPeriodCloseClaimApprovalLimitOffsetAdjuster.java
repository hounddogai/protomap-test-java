package com.acme.finance.closeops.periodclose.agreement;

public record PendingPeriodCloseClaimApprovalLimitOffsetAdjuster(double weight) implements PendingPeriodCloseClaimStep {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(PendingPeriodCloseClaim item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
