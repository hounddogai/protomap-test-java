package com.acme.finance.revrec.billing.segment;

public record BillingLedgerFloorValueOffsetAdjuster(double weight) implements BillingLedgerStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(BillingLedger item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
