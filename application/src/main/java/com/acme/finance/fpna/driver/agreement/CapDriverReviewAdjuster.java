package com.acme.finance.fpna.driver.agreement;

public record CapDriverReviewAdjuster(double cap) implements DriverReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverReview item, double value) {
        return Math.min(value, cap);
    }
}
