package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictDriverLedgerCodePrefixRule(String prefix) implements StrictDriverLedgerRule {
    @Override
    public List<String> check(StrictDriverLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
