package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRuleRequiredRegionRule(String message) implements FallbackCovenantRuleRule {
    @Override
    public List<String> check(FallbackCovenantRule item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
