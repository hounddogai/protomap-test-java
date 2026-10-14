package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingJournalBaselineApprovalLimitRangeRule(
        double min,
        double max) implements PendingJournalBaselineRule {
    @Override
    public List<String> check(PendingJournalBaseline item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
