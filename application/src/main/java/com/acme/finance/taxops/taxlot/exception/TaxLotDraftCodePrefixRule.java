package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotDraftCodePrefixRule(String prefix) implements TaxLotDraftRule {
    @Override
    public List<String> check(TaxLotDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
