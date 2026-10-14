package com.acme.finance.closeops.journal.baseline;

public record CapJournalBaselineAdjuster(double cap) implements JournalBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalBaseline item, double value) {
        return Math.min(value, cap);
    }
}
