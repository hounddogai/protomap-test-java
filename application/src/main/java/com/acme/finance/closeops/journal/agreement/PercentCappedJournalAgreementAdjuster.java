package com.acme.finance.closeops.journal.agreement;

public record PercentCappedJournalAgreementAdjuster(double percent) implements CappedJournalAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedJournalAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
