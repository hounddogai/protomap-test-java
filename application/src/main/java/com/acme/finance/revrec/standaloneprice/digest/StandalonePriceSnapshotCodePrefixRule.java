package com.acme.finance.revrec.standaloneprice.digest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StandalonePriceSnapshotCodePrefixRule(String prefix) implements StandalonePriceSnapshotRule {
    @Override
    public List<String> check(StandalonePriceSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
