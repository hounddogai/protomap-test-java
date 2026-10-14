package com.acme.finance.closeops.journal.preference;

public record MinimumJournalAssignmentAdjuster(double minimum) implements JournalAssignmentModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
