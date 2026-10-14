package com.acme.finance.revrec.deferral.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralLedgerAdjuster(double step) implements DeferralLedgerStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
