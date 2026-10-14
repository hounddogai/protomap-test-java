package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnLedgerRequiredOwnerIdRule(String message) implements GlobalTaxReturnLedgerRule {
    @Override
    public List<String> check(GlobalTaxReturnLedger item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
