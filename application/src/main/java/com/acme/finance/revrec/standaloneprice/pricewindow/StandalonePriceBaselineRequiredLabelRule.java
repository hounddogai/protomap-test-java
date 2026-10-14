package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceBaselineRequiredLabelRule(String message) implements StandalonePriceBaselineRule {
    @Override
    public List<String> check(StandalonePriceBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
