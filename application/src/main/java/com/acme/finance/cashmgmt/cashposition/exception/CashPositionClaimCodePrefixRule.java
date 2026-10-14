package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CashPositionClaimCodePrefixRule(String prefix) implements CashPositionClaimRule {
    @Override
    public List<String> check(CashPositionClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
