package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredAccrualClaimCodePrefixRule(String prefix) implements TieredAccrualClaimRule {
    @Override
    public List<String> check(TieredAccrualClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
