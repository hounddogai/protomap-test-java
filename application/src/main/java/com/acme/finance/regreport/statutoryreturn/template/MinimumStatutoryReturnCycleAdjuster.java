package com.acme.finance.regreport.statutoryreturn.template;

public record MinimumStatutoryReturnCycleAdjuster(double minimum) implements StatutoryReturnCycleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
