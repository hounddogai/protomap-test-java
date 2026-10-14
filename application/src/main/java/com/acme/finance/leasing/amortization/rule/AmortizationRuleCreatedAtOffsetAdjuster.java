package com.acme.finance.leasing.amortization.rule;

public record AmortizationRuleCreatedAtOffsetAdjuster(double weight) implements AmortizationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(AmortizationRule item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
