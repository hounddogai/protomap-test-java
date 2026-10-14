package com.acme.finance.credit.covenant.threshold;

import java.util.ArrayList;
import java.util.List;

public record LegacyCovenantScoreRequiredNameRule(String message) implements LegacyCovenantScoreRule {
    @Override
    public List<String> check(LegacyCovenantScore item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
