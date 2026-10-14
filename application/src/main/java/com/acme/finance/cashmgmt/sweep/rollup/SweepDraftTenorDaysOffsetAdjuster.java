package com.acme.finance.cashmgmt.sweep.rollup;

public record SweepDraftTenorDaysOffsetAdjuster(double weight) implements SweepDraftModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(SweepDraft item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
