package com.acme.finance.investor.commitment.audit;

import java.util.ArrayList;
import java.util.List;

public record WeightedCommitmentBaselineSummaryLengthRule(int maxLength) implements WeightedCommitmentBaselineRule {
    @Override
    public List<String> check(WeightedCommitmentBaseline item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
