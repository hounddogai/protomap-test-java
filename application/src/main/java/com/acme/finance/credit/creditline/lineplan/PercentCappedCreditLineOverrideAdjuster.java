package com.acme.finance.credit.creditline.lineplan;

public record PercentCappedCreditLineOverrideAdjuster(double percent) implements CappedCreditLineOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedCreditLineOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
