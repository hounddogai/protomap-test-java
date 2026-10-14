package com.acme.finance.fpna.driver.snapshot;

public record RollingDriverRequestEndsAtOffsetAdjuster(double weight) implements RollingDriverRequestStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(RollingDriverRequest item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
