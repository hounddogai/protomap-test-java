package com.acme.finance.regreport.statutoryreturn.group;

public record CapStatutoryReturnTargetAdjuster(double cap) implements StatutoryReturnTargetModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnTarget item, double value) {
        return Math.min(value, cap);
    }
}
