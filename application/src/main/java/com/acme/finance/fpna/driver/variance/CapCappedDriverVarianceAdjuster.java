package com.acme.finance.fpna.driver.variance;

public record CapCappedDriverVarianceAdjuster(double cap) implements CappedDriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedDriverVariance item, double value) {
        return Math.min(value, cap);
    }
}
