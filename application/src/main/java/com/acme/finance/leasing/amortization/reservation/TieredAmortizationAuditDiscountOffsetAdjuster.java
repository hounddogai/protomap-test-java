package com.acme.finance.leasing.amortization.reservation;

public record TieredAmortizationAuditDiscountOffsetAdjuster(double weight) implements TieredAmortizationAuditStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(TieredAmortizationAudit item, double value) {
        return value + item.getDiscount() * weight;
    }
}
