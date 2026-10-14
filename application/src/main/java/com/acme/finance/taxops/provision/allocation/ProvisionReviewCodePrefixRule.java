package com.acme.finance.taxops.provision.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionReviewCodePrefixRule(String prefix) implements ProvisionReviewRule {
    @Override
    public List<String> check(ProvisionReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
