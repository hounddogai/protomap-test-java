package com.acme.finance.closeops.journal.reservation;

import java.util.Map;

public record ChannelRegionalJournalDraftAdjuster(Map<String, Double> factors) implements RegionalJournalDraftStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RegionalJournalDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
