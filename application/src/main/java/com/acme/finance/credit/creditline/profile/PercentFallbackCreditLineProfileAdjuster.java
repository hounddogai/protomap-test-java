package com.acme.finance.credit.creditline.profile;

public record PercentFallbackCreditLineProfileAdjuster(double percent) implements FallbackCreditLineProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackCreditLineProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
