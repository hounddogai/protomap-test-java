package com.acme.finance.fpna.variance.draft;

public record MinimumVarianceNoticeAdjuster(double minimum) implements VarianceNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
