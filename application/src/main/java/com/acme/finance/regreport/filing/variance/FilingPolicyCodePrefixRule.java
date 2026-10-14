package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingPolicyCodePrefixRule(String prefix) implements FilingPolicyRule {
    @Override
    public List<String> check(FilingPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
