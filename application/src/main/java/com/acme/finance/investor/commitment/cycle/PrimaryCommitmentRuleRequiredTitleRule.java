package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public record PrimaryCommitmentRuleRequiredTitleRule(String message) implements PrimaryCommitmentRuleRule {
    @Override
    public List<String> check(PrimaryCommitmentRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
