package com.acme.finance.credit.covenant.notice;

public record MinimumSeasonalCovenantNoticeAdjuster(double minimum) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
