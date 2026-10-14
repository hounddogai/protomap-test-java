package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionTierCodePrefixRule(String prefix) implements ProvisionTierRule {
    @Override
    public List<String> check(ProvisionTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
