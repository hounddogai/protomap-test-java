package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantScoreCodePrefixRule(String prefix) implements CovenantScoreRule {
    @Override
    public List<String> check(CovenantScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
