package com.acme.finance.credit.covenant.covenanttarget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedCovenantTargetCodePrefixRule(String prefix) implements BatchedCovenantTargetRule {
    @Override
    public List<String> check(BatchedCovenantTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
