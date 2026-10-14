package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineRollupCodePrefixRule(String prefix) implements CreditLineRollupRule {
    @Override
    public List<String> check(CreditLineRollup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
