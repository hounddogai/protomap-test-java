package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StrictStatutoryReturnLedgerCodePrefixRule(String prefix) implements StrictStatutoryReturnLedgerRule {
    @Override
    public List<String> check(StrictStatutoryReturnLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
