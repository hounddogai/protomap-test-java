package com.acme.finance.credit.covenant.plan;

public record StrictCovenantPlanPrincipalOffsetAdjuster(double weight) implements StrictCovenantPlanModifier {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(StrictCovenantPlan item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
