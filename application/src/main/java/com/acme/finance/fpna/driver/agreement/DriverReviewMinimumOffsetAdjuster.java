package com.acme.finance.fpna.driver.agreement;

public record DriverReviewMinimumOffsetAdjuster(double weight) implements DriverReviewModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(DriverReview item, double value) {
        return value + item.getMinimum() * weight;
    }
}
