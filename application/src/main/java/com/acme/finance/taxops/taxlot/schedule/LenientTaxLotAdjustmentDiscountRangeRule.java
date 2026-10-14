package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxLotAdjustmentDiscountRangeRule(double min, double max) implements LenientTaxLotAdjustmentRule {
    @Override
    public List<String> check(LenientTaxLotAdjustment item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
