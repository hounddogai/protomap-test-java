package com.acme.finance.closeops.journal.agreement;

public record CappedJournalAgreementAmountOffsetAdjuster(double weight) implements CappedJournalAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(CappedJournalAgreement item, double value) {
        return value + item.getAmount() * weight;
    }
}
