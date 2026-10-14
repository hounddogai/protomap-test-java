package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnBaselineCostRangeRule(double min, double max) implements TaxReturnBaselineRule {
    @Override
    public List<String> check(TaxReturnBaseline item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
