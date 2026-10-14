package com.acme.finance.closeops.journal.tier;

public record CapRollingJournalAgreementAdjuster(double cap) implements RollingJournalAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingJournalAgreement item, double value) {
        return Math.min(value, cap);
    }
}
