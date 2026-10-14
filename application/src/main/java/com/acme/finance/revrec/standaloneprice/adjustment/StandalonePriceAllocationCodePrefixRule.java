package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StandalonePriceAllocationCodePrefixRule(String prefix) implements StandalonePriceAllocationRule {
    @Override
    public List<String> check(StandalonePriceAllocation item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
