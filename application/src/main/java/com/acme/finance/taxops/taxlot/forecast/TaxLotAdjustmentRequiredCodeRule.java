package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAdjustmentRequiredCodeRule(String message) implements TaxLotAdjustmentRule {
    @Override
    public List<String> check(TaxLotAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
