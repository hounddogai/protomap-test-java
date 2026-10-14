package com.acme.finance.taxops.withholding.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WithholdingClaimCodePrefixRule(String prefix) implements WithholdingClaimRule {
    @Override
    public List<String> check(WithholdingClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
