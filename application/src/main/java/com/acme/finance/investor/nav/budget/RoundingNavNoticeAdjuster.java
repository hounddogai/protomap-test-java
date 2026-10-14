package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavNoticeAdjuster(double step) implements NavNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
