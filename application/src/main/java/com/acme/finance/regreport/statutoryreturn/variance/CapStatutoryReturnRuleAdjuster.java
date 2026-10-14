package com.acme.finance.regreport.statutoryreturn.variance;

public record CapStatutoryReturnRuleAdjuster(double cap) implements StatutoryReturnRuleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnRule item, double value) {
        return Math.min(value, cap);
    }
}
