package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyCashPositionQuotaAdjuster(double step) implements LegacyCashPositionQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyCashPositionQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
