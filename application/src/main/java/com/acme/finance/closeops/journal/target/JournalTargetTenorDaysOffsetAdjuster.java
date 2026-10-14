package com.acme.finance.closeops.journal.target;

public record JournalTargetTenorDaysOffsetAdjuster(double weight) implements JournalTargetAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(JournalTarget item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
