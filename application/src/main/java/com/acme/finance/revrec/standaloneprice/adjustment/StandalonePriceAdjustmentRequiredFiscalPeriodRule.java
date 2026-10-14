package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAdjustmentRequiredFiscalPeriodRule(
        String message) implements StandalonePriceAdjustmentRule {
    @Override
    public List<String> check(StandalonePriceAdjustment item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
