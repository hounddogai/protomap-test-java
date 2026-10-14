package com.acme.finance.closeops.journal.threshold;

import java.util.Map;

public record TitleJournalNoticeAdjuster(Map<String, Double> factors) implements JournalNoticeStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(JournalNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
