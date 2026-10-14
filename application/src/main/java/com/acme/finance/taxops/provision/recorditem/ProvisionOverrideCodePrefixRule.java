package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionOverrideCodePrefixRule(String prefix) implements ProvisionOverrideRule {
    @Override
    public List<String> check(ProvisionOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
