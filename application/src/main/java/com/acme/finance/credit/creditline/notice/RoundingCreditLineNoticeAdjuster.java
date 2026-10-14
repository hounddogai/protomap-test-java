package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineNoticeAdjuster(double step) implements CreditLineNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
