package com.acme.finance.taxops.provision.provisionsummary;

public record SeasonalProvisionProfileGraceDaysOffsetAdjuster(
        double weight) implements SeasonalProvisionProfileModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(SeasonalProvisionProfile item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
