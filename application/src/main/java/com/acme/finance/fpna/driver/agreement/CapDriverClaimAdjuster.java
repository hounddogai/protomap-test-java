package com.acme.finance.fpna.driver.agreement;

public record CapDriverClaimAdjuster(double cap) implements DriverClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverClaim item, double value) {
        return Math.min(value, cap);
    }
}
