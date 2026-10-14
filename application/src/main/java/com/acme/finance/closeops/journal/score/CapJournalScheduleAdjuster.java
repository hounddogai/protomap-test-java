package com.acme.finance.closeops.journal.score;

public record CapJournalScheduleAdjuster(double cap) implements JournalScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(JournalSchedule item, double value) {
        return Math.min(value, cap);
    }
}
