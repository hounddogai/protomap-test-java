package com.acme.finance.regreport.statutoryreturn.template;

public record CapStatutoryReturnCycleAdjuster(double cap) implements StatutoryReturnCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnCycle item, double value) {
        return Math.min(value, cap);
    }
}
