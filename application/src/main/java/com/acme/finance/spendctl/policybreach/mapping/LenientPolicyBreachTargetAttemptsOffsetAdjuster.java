package com.acme.finance.spendctl.policybreach.mapping;

public record LenientPolicyBreachTargetAttemptsOffsetAdjuster(
        double weight) implements LenientPolicyBreachTargetModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(LenientPolicyBreachTarget item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
