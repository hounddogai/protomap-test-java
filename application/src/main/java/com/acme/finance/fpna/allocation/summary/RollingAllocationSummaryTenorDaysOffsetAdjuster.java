package com.acme.finance.fpna.allocation.summary;

public record RollingAllocationSummaryTenorDaysOffsetAdjuster(
        double weight) implements RollingAllocationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(RollingAllocationSummary item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
