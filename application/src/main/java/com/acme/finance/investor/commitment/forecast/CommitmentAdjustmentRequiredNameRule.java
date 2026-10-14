package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAdjustmentRequiredNameRule(String message) implements CommitmentAdjustmentRule {
    @Override
    public List<String> check(CommitmentAdjustment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
