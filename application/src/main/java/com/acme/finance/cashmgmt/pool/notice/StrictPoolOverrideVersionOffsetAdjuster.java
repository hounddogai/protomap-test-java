package com.acme.finance.cashmgmt.pool.notice;

public record StrictPoolOverrideVersionOffsetAdjuster(double weight) implements StrictPoolOverrideModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(StrictPoolOverride item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
