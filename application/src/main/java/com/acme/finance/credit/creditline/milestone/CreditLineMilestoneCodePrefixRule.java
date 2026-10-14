package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineMilestoneCodePrefixRule(String prefix) implements CreditLineMilestoneRule {
    @Override
    public List<String> check(CreditLineMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
