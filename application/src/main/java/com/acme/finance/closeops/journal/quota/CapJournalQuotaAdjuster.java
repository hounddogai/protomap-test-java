package com.acme.finance.closeops.journal.quota;

public record CapJournalQuotaAdjuster(double cap) implements JournalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalQuota item, double value) {
        return Math.min(value, cap);
    }
}
