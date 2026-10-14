package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRuleRequiredTitleRule(String message) implements FallbackCovenantRuleRule {
    @Override
    public List<String> check(FallbackCovenantRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
