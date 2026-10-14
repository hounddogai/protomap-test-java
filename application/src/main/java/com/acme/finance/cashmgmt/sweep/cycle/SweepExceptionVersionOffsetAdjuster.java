package com.acme.finance.cashmgmt.sweep.cycle;

public record SweepExceptionVersionOffsetAdjuster(double weight) implements SweepExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(SweepException item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
