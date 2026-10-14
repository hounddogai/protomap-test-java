package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnAdjustmentRequiredTitleRule(String message) implements RegionalTaxReturnAdjustmentRule {
    @Override
    public List<String> check(RegionalTaxReturnAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
