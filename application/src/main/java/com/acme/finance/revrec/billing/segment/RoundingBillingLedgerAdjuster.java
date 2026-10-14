package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingLedgerAdjuster(double step) implements BillingLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
