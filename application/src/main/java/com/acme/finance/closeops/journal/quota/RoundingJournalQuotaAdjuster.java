package com.acme.finance.closeops.journal.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalQuotaAdjuster(double step) implements JournalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
