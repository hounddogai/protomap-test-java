package com.acme.finance.leasing.amortization.audit;

public record AmortizationAuditAmountOffsetAdjuster(double weight) implements AmortizationAuditModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(AmortizationAudit item, double value) {
        return value + item.getAmount() * weight;
    }
}
