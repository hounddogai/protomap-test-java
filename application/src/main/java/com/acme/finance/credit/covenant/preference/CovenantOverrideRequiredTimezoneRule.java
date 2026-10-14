package com.acme.finance.credit.covenant.preference;

import java.util.ArrayList;
import java.util.List;

public record CovenantOverrideRequiredTimezoneRule(String message) implements CovenantOverrideRule {
    @Override
    public List<String> check(CovenantOverride item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
