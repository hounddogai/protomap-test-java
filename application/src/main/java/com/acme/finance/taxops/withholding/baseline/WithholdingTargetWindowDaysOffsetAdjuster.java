package com.acme.finance.taxops.withholding.baseline;

public record WithholdingTargetWindowDaysOffsetAdjuster(double weight) implements WithholdingTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(WithholdingTarget item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
