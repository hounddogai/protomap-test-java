package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceAdjustmentBatchSizeRangeRule(int min, int max) implements StandalonePriceAdjustmentRule {
    @Override
    public List<String> check(StandalonePriceAdjustment item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
