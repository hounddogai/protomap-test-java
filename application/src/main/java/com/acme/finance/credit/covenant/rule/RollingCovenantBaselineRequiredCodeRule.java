package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;

public record RollingCovenantBaselineRequiredCodeRule(String message) implements RollingCovenantBaselineRule {
    @Override
    public List<String> check(RollingCovenantBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
