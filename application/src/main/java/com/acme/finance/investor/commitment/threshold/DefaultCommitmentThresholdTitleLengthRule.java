package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentThresholdTitleLengthRule(int maxLength) implements DefaultCommitmentThresholdRule {
    @Override
    public List<String> check(DefaultCommitmentThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
