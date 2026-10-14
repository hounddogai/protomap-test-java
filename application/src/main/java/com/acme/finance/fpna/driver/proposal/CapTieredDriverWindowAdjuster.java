package com.acme.finance.fpna.driver.proposal;

public record CapTieredDriverWindowAdjuster(double cap) implements TieredDriverWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredDriverWindow item, double value) {
        return Math.min(value, cap);
    }
}
