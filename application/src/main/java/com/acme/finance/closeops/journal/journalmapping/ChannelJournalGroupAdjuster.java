package com.acme.finance.closeops.journal.journalmapping;

import java.util.Map;

public record ChannelJournalGroupAdjuster(Map<String, Double> factors) implements JournalGroupModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(JournalGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
