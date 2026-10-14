package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedLeaseRuleCodePrefixRule(String prefix) implements WeightedLeaseRuleRule {
    @Override
    public List<String> check(WeightedLeaseRule item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
