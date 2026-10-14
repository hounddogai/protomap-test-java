package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachWindowRequiredLabelRule(String message) implements LegacyPolicyBreachWindowRule {
    @Override
    public List<String> check(LegacyPolicyBreachWindow item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
