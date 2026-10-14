package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentThresholdRequiredCodeRule(String message) implements DefaultCommitmentThresholdRule {
    @Override
    public List<String> check(DefaultCommitmentThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
