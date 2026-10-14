package com.acme.finance.closeops.journal.agreement;

public record CapCappedJournalAgreementAdjuster(double cap) implements CappedJournalAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedJournalAgreement item, double value) {
        return Math.min(value, cap);
    }
}
