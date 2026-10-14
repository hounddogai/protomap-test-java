package com.acme.finance.taxops.taxreturn.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalTaxReturnLedgerOwnerIdLengthRule(int maxLength) implements GlobalTaxReturnLedgerRule {
    @Override
    public List<String> check(GlobalTaxReturnLedger item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
