package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePreferenceRequiredUnitRule(String message) implements PeriodClosePreferenceRule {
    @Override
    public List<String> check(PeriodClosePreference item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
