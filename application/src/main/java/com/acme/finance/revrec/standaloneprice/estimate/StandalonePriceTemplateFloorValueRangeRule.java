package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTemplateFloorValueRangeRule(
        double min,
        double max) implements StandalonePriceTemplateRule {
    @Override
    public List<String> check(StandalonePriceTemplate item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
