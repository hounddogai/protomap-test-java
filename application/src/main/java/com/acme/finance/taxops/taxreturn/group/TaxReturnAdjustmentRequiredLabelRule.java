package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAdjustmentRequiredLabelRule(String message) implements TaxReturnAdjustmentRule {
    @Override
    public List<String> check(TaxReturnAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
