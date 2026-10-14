package com.acme.finance.taxops.taxlot.rollup;

import java.util.ArrayList;
import java.util.List;

public record TaxLotRollupTaxRateRangeRule(double min, double max) implements TaxLotRollupRule {
    @Override
    public List<String> check(TaxLotRollup item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
