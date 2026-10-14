package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientTaxReturnDraftCodePrefixRule(String prefix) implements LenientTaxReturnDraftRule {
    @Override
    public List<String> check(LenientTaxReturnDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
