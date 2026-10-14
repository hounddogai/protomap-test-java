package com.acme.finance.fpna.planversion.ledger;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionPolicyRequiredNameRule(String message) implements PlanVersionPolicyRule {
    @Override
    public List<String> check(PlanVersionPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
