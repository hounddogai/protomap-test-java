package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralBudgetCodePrefixRule(String prefix) implements DeferralBudgetRule {
    @Override
    public List<String> check(DeferralBudget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
