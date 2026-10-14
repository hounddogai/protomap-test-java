package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedRenewalGroupCodePrefixRule(String prefix) implements BatchedRenewalGroupRule {
    @Override
    public List<String> check(BatchedRenewalGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
