package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record TieredPolicyBreachScoreRequiredCodeRule(String message) implements TieredPolicyBreachScoreRule {
    @Override
    public List<String> check(TieredPolicyBreachScore item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
