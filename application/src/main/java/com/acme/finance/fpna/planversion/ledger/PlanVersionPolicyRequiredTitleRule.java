package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionPolicyRequiredTitleRule(String message) implements PlanVersionPolicyRule {
    @Override
    public List<String> check(PlanVersionPolicy item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
