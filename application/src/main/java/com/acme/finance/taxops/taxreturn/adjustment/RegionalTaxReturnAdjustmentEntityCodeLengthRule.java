package com.acme.finance.taxops.taxreturn.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxReturnAdjustmentEntityCodeLengthRule(
        int maxLength) implements RegionalTaxReturnAdjustmentRule {
    @Override
    public List<String> check(RegionalTaxReturnAdjustment item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
