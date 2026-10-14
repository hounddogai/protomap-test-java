package com.acme.finance.leasing.renewal.forecast;

public record MinimumRenewalNoticeAdjuster(double minimum) implements RenewalNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
