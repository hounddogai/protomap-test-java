package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingAccrualClaimCodePrefixRule(String prefix) implements RollingAccrualClaimRule {
    @Override
    public List<String> check(RollingAccrualClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
