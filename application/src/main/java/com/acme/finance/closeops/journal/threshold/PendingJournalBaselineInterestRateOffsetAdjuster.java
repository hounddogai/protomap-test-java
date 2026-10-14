package com.acme.finance.closeops.journal.threshold;

public record PendingJournalBaselineInterestRateOffsetAdjuster(
        double weight) implements PendingJournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PendingJournalBaseline item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
