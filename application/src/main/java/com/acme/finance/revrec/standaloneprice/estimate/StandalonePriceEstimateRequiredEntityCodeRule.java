package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceEstimateRequiredEntityCodeRule(String message) implements StandalonePriceEstimateRule {
    @Override
    public List<String> check(StandalonePriceEstimate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
