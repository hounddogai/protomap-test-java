package com.acme.finance.regreport.filing.filingsummary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingFilingRuleCodePrefixRule(String prefix) implements PendingFilingRuleRule {
    @Override
    public List<String> check(PendingFilingRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
