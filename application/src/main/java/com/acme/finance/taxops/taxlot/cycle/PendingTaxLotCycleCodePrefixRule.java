package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingTaxLotCycleCodePrefixRule(String prefix) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
