package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackCovenantRecordCodePrefixRule(String prefix) implements FallbackCovenantRecordRule {
    @Override
    public List<String> check(FallbackCovenantRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
