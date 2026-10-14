package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAdjustmentRequiredLabelRule(String message) implements StandalonePriceAdjustmentRule {
    @Override
    public List<String> check(StandalonePriceAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
