package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackRightOfUseBudgetCodePrefixRule(String prefix) implements FallbackRightOfUseBudgetRule {
    @Override
    public List<String> check(FallbackRightOfUseBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
