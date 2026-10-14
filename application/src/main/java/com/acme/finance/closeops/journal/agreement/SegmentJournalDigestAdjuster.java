package com.acme.finance.closeops.journal.agreement;

import java.util.Map;

public record SegmentJournalDigestAdjuster(Map<String, Double> factors) implements JournalDigestFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(JournalDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
