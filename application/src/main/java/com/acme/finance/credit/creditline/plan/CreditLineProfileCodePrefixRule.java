package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineProfileCodePrefixRule(String prefix) implements CreditLineProfileRule {
    @Override
    public List<String> check(CreditLineProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
