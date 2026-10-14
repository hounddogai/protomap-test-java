package com.acme.finance.investor.capitalcall.manifest;

public record MinimumCapitalCallNoticeAdjuster(double minimum) implements CapitalCallNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
