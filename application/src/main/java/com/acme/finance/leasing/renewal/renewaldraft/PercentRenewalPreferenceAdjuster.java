package com.acme.finance.leasing.renewal.renewaldraft;

public record PercentRenewalPreferenceAdjuster(double percent) implements RenewalPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RenewalPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
