package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.List;

public record GlobalNexusLedgerRequiredCostCenterRule(String message) implements GlobalNexusLedgerRule {
    @Override
    public List<String> check(GlobalNexusLedger item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
