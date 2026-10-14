package com.acme.finance.closeops.journal.target;

public record PendingJournalDigestBookingDateOffsetAdjuster(double weight) implements PendingJournalDigestStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(PendingJournalDigest item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
