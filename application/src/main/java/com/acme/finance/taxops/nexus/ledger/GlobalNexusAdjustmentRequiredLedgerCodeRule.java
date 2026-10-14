package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusAdjustmentRequiredLedgerCodeRule(String message) implements GlobalNexusAdjustmentRule {
    @Override
    public List<String> check(GlobalNexusAdjustment item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
