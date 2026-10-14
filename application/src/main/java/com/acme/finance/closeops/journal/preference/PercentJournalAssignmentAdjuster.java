package com.acme.finance.closeops.journal.preference;

public record PercentJournalAssignmentAdjuster(double percent) implements JournalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
