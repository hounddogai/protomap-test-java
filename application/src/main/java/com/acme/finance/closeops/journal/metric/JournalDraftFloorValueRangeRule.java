package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalDraftFloorValueRangeRule(double min, double max) implements JournalDraftRule {
    @Override
    public List<String> check(JournalDraft item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
