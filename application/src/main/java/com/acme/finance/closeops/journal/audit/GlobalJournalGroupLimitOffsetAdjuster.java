package com.acme.finance.closeops.journal.audit;

public record GlobalJournalGroupLimitOffsetAdjuster(double weight) implements GlobalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(GlobalJournalGroup item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
