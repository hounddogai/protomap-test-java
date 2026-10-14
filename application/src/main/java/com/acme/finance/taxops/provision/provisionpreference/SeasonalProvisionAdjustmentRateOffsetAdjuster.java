package com.acme.finance.taxops.provision.provisionpreference;

public record SeasonalProvisionAdjustmentRateOffsetAdjuster(
        double weight) implements SeasonalProvisionAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(SeasonalProvisionAdjustment item, double value) {
        return value + item.getRate() * weight;
    }
}
