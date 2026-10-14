package com.acme.finance.taxops.taxlot.metric;

import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotTierRequiredCodeRule(String message) implements TieredTaxLotTierRule {
    @Override
    public List<String> check(TieredTaxLotTier item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
