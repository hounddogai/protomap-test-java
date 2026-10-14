package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotSlotCodePrefixRule(String prefix) implements TaxLotSlotRule {
    @Override
    public List<String> check(TaxLotSlot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
