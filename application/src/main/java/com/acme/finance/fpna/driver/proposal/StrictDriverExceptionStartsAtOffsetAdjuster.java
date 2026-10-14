package com.acme.finance.fpna.driver.proposal;

public record StrictDriverExceptionStartsAtOffsetAdjuster(double weight) implements StrictDriverExceptionFactor {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(StrictDriverException item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
