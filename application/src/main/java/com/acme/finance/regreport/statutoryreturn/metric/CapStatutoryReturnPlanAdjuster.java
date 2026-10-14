package com.acme.finance.regreport.statutoryreturn.metric;

public record CapStatutoryReturnPlanAdjuster(double cap) implements StatutoryReturnPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnPlan item, double value) {
        return Math.min(value, cap);
    }
}
