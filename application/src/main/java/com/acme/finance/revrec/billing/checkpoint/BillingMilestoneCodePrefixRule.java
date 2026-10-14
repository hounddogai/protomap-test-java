package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingMilestoneCodePrefixRule(String prefix) implements BillingMilestoneRule {
    @Override
    public List<String> check(BillingMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
