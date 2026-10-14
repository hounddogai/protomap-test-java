package com.acme.finance.regreport.filing.snapshot;

public record PercentFilingPreferenceAdjuster(double percent) implements FilingPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
