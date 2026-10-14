package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record LenientPerformanceObligationProfileTenorDaysOffsetAdjuster(
        double weight) implements LenientPerformanceObligationProfileStep {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LenientPerformanceObligationProfile item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
