package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingDraftAdjuster(double step) implements BillingDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
