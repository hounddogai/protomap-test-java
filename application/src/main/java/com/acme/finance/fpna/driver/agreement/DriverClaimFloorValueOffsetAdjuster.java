package com.acme.finance.fpna.driver.agreement;

public record DriverClaimFloorValueOffsetAdjuster(double weight) implements DriverClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(DriverClaim item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
