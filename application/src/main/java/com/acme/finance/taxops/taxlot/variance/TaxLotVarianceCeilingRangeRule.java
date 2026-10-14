package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.List;

public record TaxLotVarianceCeilingRangeRule(double min, double max) implements TaxLotVarianceRule {
    @Override
    public List<String> check(TaxLotVariance item) {
        double value = item.getCeiling();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ceiling %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
