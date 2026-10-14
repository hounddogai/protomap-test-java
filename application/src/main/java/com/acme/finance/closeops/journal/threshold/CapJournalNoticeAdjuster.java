package com.acme.finance.closeops.journal.threshold;

public record CapJournalNoticeAdjuster(double cap) implements JournalNoticeStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalNotice item, double value) {
        return Math.min(value, cap);
    }
}
