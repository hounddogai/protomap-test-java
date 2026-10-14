package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAdjustmentCategoryLengthRule(int maxLength) implements TaxLotAdjustmentRule {
    @Override
    public List<String> check(TaxLotAdjustment item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
