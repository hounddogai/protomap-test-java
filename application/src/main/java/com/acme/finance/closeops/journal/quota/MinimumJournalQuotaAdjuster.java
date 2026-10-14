package com.acme.finance.closeops.journal.quota;

public record MinimumJournalQuotaAdjuster(double minimum) implements JournalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(JournalQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
