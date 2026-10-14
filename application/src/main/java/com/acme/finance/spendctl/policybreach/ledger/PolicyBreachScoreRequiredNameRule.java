package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachScoreRequiredNameRule(String message) implements PolicyBreachScoreRule {
    @Override
    public List<String> check(PolicyBreachScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
