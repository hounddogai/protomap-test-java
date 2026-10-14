package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedProvisionWindowCodePrefixRule(String prefix) implements CappedProvisionWindowRule {
    @Override
    public List<String> check(CappedProvisionWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
