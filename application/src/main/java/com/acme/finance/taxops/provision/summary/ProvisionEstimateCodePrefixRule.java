package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionEstimateCodePrefixRule(String prefix) implements ProvisionEstimateRule {
    @Override
    public List<String> check(ProvisionEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
