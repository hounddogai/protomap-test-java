package com.acme.finance.regreport.statutoryreturn.entry;

public record PercentStatutoryReturnProfileAdjuster(double percent) implements StatutoryReturnProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
