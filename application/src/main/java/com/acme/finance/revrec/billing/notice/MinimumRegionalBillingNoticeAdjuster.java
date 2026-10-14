package com.acme.finance.revrec.billing.notice;

public record MinimumRegionalBillingNoticeAdjuster(double minimum) implements RegionalBillingNoticeModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalBillingNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
