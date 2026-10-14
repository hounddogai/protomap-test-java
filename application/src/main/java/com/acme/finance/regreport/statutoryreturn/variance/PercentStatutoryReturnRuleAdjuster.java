package com.acme.finance.regreport.statutoryreturn.variance;

public record PercentStatutoryReturnRuleAdjuster(double percent) implements StatutoryReturnRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
