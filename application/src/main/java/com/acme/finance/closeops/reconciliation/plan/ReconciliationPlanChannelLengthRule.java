package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPlanChannelLengthRule(int maxLength) implements ReconciliationPlanRule {
    @Override
    public List<String> check(ReconciliationPlan item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
