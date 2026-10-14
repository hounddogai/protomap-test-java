package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineTargetCodePrefixRule(String prefix) implements CreditLineTargetRule {
    @Override
    public List<String> check(CreditLineTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
