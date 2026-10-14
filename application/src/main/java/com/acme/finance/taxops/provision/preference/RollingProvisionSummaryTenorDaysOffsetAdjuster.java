package com.acme.finance.taxops.provision.preference;

public record RollingProvisionSummaryTenorDaysOffsetAdjuster(double weight) implements RollingProvisionSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(RollingProvisionSummary item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
