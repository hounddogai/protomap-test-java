package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnProfileCostCenterLengthRule(int maxLength) implements TaxReturnProfileRule {
    @Override
    public List<String> check(TaxReturnProfile item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
