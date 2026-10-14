package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualNoticeAdjuster(double step) implements AccrualNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
