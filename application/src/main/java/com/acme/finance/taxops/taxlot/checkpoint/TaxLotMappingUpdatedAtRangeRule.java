package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record TaxLotMappingUpdatedAtRangeRule(int min, int max) implements TaxLotMappingRule {
    @Override
    public List<String> check(TaxLotMapping item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
