package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStandalonePriceWindowRequiredLabelRule(
        String message) implements SeasonalStandalonePriceWindowRule {
    @Override
    public List<String> check(SeasonalStandalonePriceWindow item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
