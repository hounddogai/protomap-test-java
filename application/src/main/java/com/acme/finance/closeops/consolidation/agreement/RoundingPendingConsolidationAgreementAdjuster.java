package com.acme.finance.closeops.consolidation.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingConsolidationAgreementAdjuster(
        double step) implements PendingConsolidationAgreementFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingConsolidationAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
