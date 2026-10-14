package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotEntryCodePrefixRule(String prefix) implements TaxLotEntryRule {
    @Override
    public List<String> check(TaxLotEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
