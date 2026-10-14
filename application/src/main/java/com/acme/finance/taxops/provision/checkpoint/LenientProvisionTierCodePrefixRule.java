package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientProvisionTierCodePrefixRule(String prefix) implements LenientProvisionTierRule {
    @Override
    public List<String> check(LenientProvisionTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
