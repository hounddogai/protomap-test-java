package com.acme.finance.credit.creditline.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLinePlanCodePrefixRule(String prefix) implements CreditLinePlanRule {
    @Override
    public List<String> check(CreditLinePlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
