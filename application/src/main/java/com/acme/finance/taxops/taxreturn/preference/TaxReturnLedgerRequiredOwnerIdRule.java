package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnLedgerRequiredOwnerIdRule(String message) implements TaxReturnLedgerRule {
    @Override
    public List<String> check(TaxReturnLedger item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
