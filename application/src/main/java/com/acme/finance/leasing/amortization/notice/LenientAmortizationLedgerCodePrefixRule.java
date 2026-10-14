package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientAmortizationLedgerCodePrefixRule(String prefix) implements LenientAmortizationLedgerRule {
    @Override
    public List<String> check(LenientAmortizationLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
