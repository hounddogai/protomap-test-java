package com.acme.finance.taxops.taxreturn.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnProfileRequiredOwnerIdRule(String message) implements TaxReturnProfileRule {
    @Override
    public List<String> check(TaxReturnProfile item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
