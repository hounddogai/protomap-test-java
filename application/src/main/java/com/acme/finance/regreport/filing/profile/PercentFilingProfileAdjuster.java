package com.acme.finance.regreport.filing.profile;

public record PercentFilingProfileAdjuster(double percent) implements FilingProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
