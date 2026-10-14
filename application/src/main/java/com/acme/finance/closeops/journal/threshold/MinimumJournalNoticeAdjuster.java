package com.acme.finance.closeops.journal.threshold;

public record MinimumJournalNoticeAdjuster(double minimum) implements JournalNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
