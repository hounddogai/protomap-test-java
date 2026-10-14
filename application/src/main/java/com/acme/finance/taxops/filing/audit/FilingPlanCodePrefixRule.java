package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingPlanCodePrefixRule(String prefix) implements FilingPlanRule {
    @Override
    public List<String> check(FilingPlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
