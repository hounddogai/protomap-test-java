package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentThresholdRequiredCodeRule(String message) implements CommitmentThresholdRule {
    @Override
    public List<String> check(CommitmentThreshold item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
