package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TieredTaxLotTierCodePrefixRule(String prefix) implements TieredTaxLotTierRule {
    @Override
    public List<String> check(TieredTaxLotTier item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
