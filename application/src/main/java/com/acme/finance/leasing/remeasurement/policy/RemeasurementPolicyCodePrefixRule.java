package com.acme.finance.leasing.remeasurement.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RemeasurementPolicyCodePrefixRule(String prefix) implements RemeasurementPolicyRule {
    @Override
    public List<String> check(RemeasurementPolicy item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
