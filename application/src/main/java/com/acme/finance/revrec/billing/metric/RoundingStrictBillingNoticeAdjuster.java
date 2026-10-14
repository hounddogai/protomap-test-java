package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictBillingNoticeAdjuster(double step) implements StrictBillingNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictBillingNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
