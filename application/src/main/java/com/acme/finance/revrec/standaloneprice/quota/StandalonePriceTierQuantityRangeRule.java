package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceTierQuantityRangeRule(int min, int max) implements StandalonePriceTierRule {
    @Override
    public List<String> check(StandalonePriceTier item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
