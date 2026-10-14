package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public record RegionalAccrualMappingRequiredNotesRule(String message) implements RegionalAccrualMappingRule {
    @Override
    public List<String> check(RegionalAccrualMapping item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
