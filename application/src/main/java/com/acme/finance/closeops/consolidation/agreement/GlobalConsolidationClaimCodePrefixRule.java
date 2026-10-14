package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalConsolidationClaimCodePrefixRule(String prefix) implements GlobalConsolidationClaimRule {
    @Override
    public List<String> check(GlobalConsolidationClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
