package com.acme.finance.spendctl.policybreach.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachCycleRequiredPhoneRule(String message) implements LegacyPolicyBreachCycleRule {
    @Override
    public List<String> check(LegacyPolicyBreachCycle item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
