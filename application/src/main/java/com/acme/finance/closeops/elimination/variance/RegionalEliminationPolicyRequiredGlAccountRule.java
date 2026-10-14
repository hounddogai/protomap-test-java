package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.List;

public record RegionalEliminationPolicyRequiredGlAccountRule(String message) implements RegionalEliminationPolicyRule {
    @Override
    public List<String> check(RegionalEliminationPolicy item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
