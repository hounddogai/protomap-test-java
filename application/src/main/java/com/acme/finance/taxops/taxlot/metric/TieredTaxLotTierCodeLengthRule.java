package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotTierCodeLengthRule(int maxLength) implements TieredTaxLotTierRule {
    @Override
    public List<String> check(TieredTaxLotTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
