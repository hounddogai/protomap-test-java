package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;

public record TaxLotSlotCostRangeRule(double min, double max) implements TaxLotSlotRule {
    @Override
    public List<String> check(TaxLotSlot item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
