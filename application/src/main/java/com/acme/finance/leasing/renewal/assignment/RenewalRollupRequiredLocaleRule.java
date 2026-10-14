package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public record RenewalRollupRequiredLocaleRule(String message) implements RenewalRollupRule {
    @Override
    public List<String> check(RenewalRollup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
