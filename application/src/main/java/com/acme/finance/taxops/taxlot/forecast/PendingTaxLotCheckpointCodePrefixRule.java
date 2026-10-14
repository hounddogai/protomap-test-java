package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingTaxLotCheckpointCodePrefixRule(String prefix) implements PendingTaxLotCheckpointRule {
    @Override
    public List<String> check(PendingTaxLotCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
