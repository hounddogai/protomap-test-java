package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record PendingTaxLotCycleQuantityRangeRule(int min, int max) implements PendingTaxLotCycleRule {
    @Override
    public List<String> check(PendingTaxLotCycle item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
