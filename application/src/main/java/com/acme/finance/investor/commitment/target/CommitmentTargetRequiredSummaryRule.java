package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record CommitmentTargetRequiredSummaryRule(String message) implements CommitmentTargetRule {
    @Override
    public List<String> check(CommitmentTarget item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
