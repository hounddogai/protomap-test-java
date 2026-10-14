package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record CommitmentTargetSummaryLengthRule(int maxLength) implements CommitmentTargetRule {
    @Override
    public List<String> check(CommitmentTarget item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
