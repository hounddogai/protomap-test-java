package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.List;

public record DefaultTaxLotMappingBudgetRangeRule(double min, double max) implements DefaultTaxLotMappingRule {
    @Override
    public List<String> check(DefaultTaxLotMapping item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
