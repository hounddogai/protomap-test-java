package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAdjustmentRequiredLabelRule(String message) implements TaxLotAdjustmentRule {
    @Override
    public List<String> check(TaxLotAdjustment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
