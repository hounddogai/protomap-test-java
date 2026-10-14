package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedJournalAgreementAdjuster(double step) implements CappedJournalAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedJournalAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
