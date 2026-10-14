package com.acme.finance.taxops.taxreturn.returnpolicy;

import java.util.ArrayList;
import java.util.List;

public record LenientTaxReturnLedgerRequiredOwnerIdRule(String message) implements LenientTaxReturnLedgerRule {
    @Override
    public List<String> check(LenientTaxReturnLedger item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
