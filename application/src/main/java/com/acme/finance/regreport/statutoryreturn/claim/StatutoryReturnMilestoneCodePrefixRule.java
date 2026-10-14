package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnMilestoneCodePrefixRule(String prefix) implements StatutoryReturnMilestoneRule {
    @Override
    public List<String> check(StatutoryReturnMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
