package com.acme.finance.fpna.variance.cycle;

public record VarianceLedgerWindowDaysOffsetAdjuster(double weight) implements VarianceLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(VarianceLedger item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
