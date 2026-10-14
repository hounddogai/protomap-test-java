package com.acme.finance.investor.commitment.baseline;

import java.util.ArrayList;
import java.util.List;

public record CommitmentBaselineRequiredGlAccountRule(String message) implements CommitmentBaselineRule {
    @Override
    public List<String> check(CommitmentBaseline item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
