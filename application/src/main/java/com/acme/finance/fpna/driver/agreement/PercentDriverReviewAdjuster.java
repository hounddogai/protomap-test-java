package com.acme.finance.fpna.driver.agreement;

public record PercentDriverReviewAdjuster(double percent) implements DriverReviewModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DriverReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
