package com.acme.finance.leasing.renewal.exception;

public record BatchedRenewalRuleEndsAtOffsetAdjuster(double weight) implements BatchedRenewalRuleModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(BatchedRenewalRule item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
