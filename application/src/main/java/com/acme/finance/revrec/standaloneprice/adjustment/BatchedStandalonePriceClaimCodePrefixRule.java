package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedStandalonePriceClaimCodePrefixRule(String prefix) implements BatchedStandalonePriceClaimRule {
    @Override
    public List<String> check(BatchedStandalonePriceClaim item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
