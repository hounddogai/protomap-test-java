package com.acme.finance.credit.covenant.plan;

public record CapStrictCovenantPlanAdjuster(double cap) implements StrictCovenantPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictCovenantPlan item, double value) {
        return Math.min(value, cap);
    }
}
