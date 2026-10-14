package com.acme.finance.closeops.journal.metric;

import java.util.ArrayList;
import java.util.List;

public record JournalMetricRequiredSourceRule(String message) implements JournalMetricRule {
    @Override
    public List<String> check(JournalMetric item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
