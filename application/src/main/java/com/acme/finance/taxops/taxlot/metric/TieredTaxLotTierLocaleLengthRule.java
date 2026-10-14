package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotTierLocaleLengthRule(int maxLength) implements TieredTaxLotTierRule {
    @Override
    public List<String> check(TieredTaxLotTier item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
