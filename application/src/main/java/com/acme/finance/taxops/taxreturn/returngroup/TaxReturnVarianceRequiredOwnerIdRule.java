package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnVarianceRequiredOwnerIdRule(String message) implements TaxReturnVarianceRule {
    @Override
    public List<String> check(TaxReturnVariance item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
