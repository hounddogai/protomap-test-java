package com.acme.finance.regreport.statutoryreturn.cycle;

public record PercentStatutoryReturnPolicyAdjuster(double percent) implements StatutoryReturnPolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
