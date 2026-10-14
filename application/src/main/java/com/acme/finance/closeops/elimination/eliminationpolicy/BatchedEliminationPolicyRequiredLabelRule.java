package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationPolicyRequiredLabelRule(String message) implements BatchedEliminationPolicyRule {
    @Override
    public List<String> check(BatchedEliminationPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
