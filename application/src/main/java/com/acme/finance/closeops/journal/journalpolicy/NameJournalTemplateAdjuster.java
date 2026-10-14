package com.acme.finance.closeops.journal.journalpolicy;

import java.util.Map;

public record NameJournalTemplateAdjuster(Map<String, Double> factors) implements JournalTemplateModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(JournalTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
