package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceOverrideCapacityRangeRule(int min, int max) implements StandalonePriceOverrideRule {
    @Override
    public List<String> check(StandalonePriceOverride item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
