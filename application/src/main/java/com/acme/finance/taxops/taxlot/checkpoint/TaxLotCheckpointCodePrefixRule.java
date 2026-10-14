package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TaxLotCheckpointCodePrefixRule(String prefix) implements TaxLotCheckpointRule {
    @Override
    public List<String> check(TaxLotCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
