package com.acme.finance.investor.distribution.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionClaimCodePrefixRule(String prefix) implements DistributionClaimRule {
    @Override
    public List<String> check(DistributionClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
