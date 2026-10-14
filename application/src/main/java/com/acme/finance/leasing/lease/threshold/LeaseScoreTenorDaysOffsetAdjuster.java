package com.acme.finance.leasing.lease.threshold;

public record LeaseScoreTenorDaysOffsetAdjuster(double weight) implements LeaseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LeaseScore item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
