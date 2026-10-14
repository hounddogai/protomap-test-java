package com.acme.finance.investor.commitment.window;

import java.util.ArrayList;
import java.util.List;

public record CommitmentRuleRetriesRangeRule(int min, int max) implements CommitmentRuleRule {
    @Override
    public List<String> check(CommitmentRule item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
