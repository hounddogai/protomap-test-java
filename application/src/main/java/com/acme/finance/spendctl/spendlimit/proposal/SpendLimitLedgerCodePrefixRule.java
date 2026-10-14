package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitLedgerCodePrefixRule(String prefix) implements SpendLimitLedgerRule {
    @Override
    public List<String> check(SpendLimitLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
