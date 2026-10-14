package com.acme.finance.closeops.journal.journalmapping;

public record RegionalJournalGroupBookingDateOffsetAdjuster(double weight) implements RegionalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(RegionalJournalGroup item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
