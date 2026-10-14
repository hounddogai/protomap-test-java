package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;

public record TaxLotTierRequiredCodeRule(String message) implements TaxLotTierRule {
    @Override
    public List<String> check(TaxLotTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
