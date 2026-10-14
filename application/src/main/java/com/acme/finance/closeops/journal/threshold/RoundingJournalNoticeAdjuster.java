package com.acme.finance.closeops.journal.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingJournalNoticeAdjuster(double step) implements JournalNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(JournalNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
