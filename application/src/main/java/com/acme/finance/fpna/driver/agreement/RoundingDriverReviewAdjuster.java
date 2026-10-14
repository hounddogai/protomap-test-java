package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverReviewAdjuster(double step) implements DriverReviewModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
