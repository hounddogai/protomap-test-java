package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ExposureClaimCodePrefixRule(String prefix) implements ExposureClaimRule {
    @Override
    public List<String> check(ExposureClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
