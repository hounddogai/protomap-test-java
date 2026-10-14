package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedCommitmentBaselineRequiredSummaryRule(String message) implements WeightedCommitmentBaselineRule {
    @Override
    public List<String> check(WeightedCommitmentBaseline item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
