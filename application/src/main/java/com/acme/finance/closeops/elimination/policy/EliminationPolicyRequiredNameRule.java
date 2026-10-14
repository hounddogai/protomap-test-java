package com.acme.finance.closeops.elimination.policy;

import java.util.ArrayList;
import java.util.List;

public record EliminationPolicyRequiredNameRule(String message) implements EliminationPolicyRule {
    @Override
    public List<String> check(EliminationPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
