package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentThresholdCodeLengthRule(int maxLength) implements DefaultCommitmentThresholdRule {
    @Override
    public List<String> check(DefaultCommitmentThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
