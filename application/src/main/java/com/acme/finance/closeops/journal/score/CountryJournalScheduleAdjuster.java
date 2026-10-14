package com.acme.finance.closeops.journal.score;

import java.util.Map;

public record CountryJournalScheduleAdjuster(Map<String, Double> factors) implements JournalScheduleAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(JournalSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
