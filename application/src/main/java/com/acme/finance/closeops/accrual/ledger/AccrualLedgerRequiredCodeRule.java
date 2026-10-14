package com.acme.finance.closeops.accrual.ledger;

import java.util.ArrayList;
import java.util.List;

public record AccrualLedgerRequiredCodeRule(String message) implements AccrualLedgerRule {
    @Override
    public List<String> check(AccrualLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
