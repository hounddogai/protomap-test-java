package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalOverrideRequiredTitleRule(String message) implements RenewalOverrideRule {
    @Override
    public List<String> check(RenewalOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
