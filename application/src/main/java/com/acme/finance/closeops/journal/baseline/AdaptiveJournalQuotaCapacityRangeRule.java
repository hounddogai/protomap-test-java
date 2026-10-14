package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalQuotaCapacityRangeRule(int min, int max) implements AdaptiveJournalQuotaRule {
    @Override
    public List<String> check(AdaptiveJournalQuota item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
