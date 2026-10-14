package com.acme.finance.credit.exposure.exposuresegment;

public record GlobalExposureEntryInterestRateOffsetAdjuster(double weight) implements GlobalExposureEntryModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(GlobalExposureEntry item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
