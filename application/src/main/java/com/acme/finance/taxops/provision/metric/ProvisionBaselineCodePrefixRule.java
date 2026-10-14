package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionBaselineCodePrefixRule(String prefix) implements ProvisionBaselineRule {
    @Override
    public List<String> check(ProvisionBaseline item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
