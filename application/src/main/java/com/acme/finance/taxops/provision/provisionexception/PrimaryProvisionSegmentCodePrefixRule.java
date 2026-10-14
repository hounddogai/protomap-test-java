package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PrimaryProvisionSegmentCodePrefixRule(String prefix) implements PrimaryProvisionSegmentRule {
    @Override
    public List<String> check(PrimaryProvisionSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
