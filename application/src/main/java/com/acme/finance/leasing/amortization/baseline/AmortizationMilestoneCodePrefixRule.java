package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationMilestoneCodePrefixRule(String prefix) implements AmortizationMilestoneRule {
    @Override
    public List<String> check(AmortizationMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
