package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record FilingLedgerRequiredRegionRule(String message) implements FilingLedgerRule {
    @Override
    public List<String> check(FilingLedger item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
