package com.acme.finance.taxops.taxlot.cycle;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRecordDiscountRangeRule(double min, double max) implements TaxLotRecordRule {
    @Override
    public List<String> check(TaxLotRecord item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
