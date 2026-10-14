package com.acme.finance.revrec.billing.budget;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingEstimateRevisionRangeRule(int min, int max) implements RegionalBillingEstimateRule {
    @Override
    public List<String> check(RegionalBillingEstimate item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
