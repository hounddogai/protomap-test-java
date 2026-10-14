package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.List;

public record CappedAccrualLedgerRequiredOwnerIdRule(String message) implements CappedAccrualLedgerRule {
    @Override
    public List<String> check(CappedAccrualLedger item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
