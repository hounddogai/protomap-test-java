package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalQuotaRatioRangeRule(double min, double max) implements AdaptiveJournalQuotaRule {
    @Override
    public List<String> check(AdaptiveJournalQuota item) {
        double value = item.getRatio();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ratio %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
