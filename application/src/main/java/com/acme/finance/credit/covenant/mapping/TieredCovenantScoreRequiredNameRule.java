package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantScoreRequiredNameRule(String message) implements TieredCovenantScoreRule {
    @Override
    public List<String> check(TieredCovenantScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
