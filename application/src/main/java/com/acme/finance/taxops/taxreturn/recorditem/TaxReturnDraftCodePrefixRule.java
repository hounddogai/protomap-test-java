package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxReturnDraftCodePrefixRule(String prefix) implements TaxReturnDraftRule {
    @Override
    public List<String> check(TaxReturnDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
