package com.acme.finance.investor.nav.budget;

public record MinimumNavNoticeAdjuster(double minimum) implements NavNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
