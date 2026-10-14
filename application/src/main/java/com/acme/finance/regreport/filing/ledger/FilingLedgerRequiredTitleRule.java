package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record FilingLedgerRequiredTitleRule(String message) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
