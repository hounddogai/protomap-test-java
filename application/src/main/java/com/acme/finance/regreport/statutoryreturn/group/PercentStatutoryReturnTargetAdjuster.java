package com.acme.finance.regreport.statutoryreturn.group;

public record PercentStatutoryReturnTargetAdjuster(double percent) implements StatutoryReturnTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
