package com.acme.finance.leasing.amortization.rule;

public record TieredAmortizationSnapshotApprovalLimitOffsetAdjuster(
        double weight) implements TieredAmortizationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(TieredAmortizationSnapshot item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
