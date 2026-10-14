package com.acme.finance.credit.limitbreach.breachsnapshot;

public record ManualLimitBreachSnapshotApprovalLimitOffsetAdjuster(
        double weight) implements ManualLimitBreachSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ManualLimitBreachSnapshot item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
