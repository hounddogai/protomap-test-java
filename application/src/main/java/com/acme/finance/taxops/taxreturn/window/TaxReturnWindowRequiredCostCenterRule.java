package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnWindowRequiredCostCenterRule(String message) implements TaxReturnWindowRule {
    @Override
    public List<String> check(TaxReturnWindow item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
