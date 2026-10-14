package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalCovenantNoticeAdjuster(double step) implements SeasonalCovenantNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalCovenantNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
