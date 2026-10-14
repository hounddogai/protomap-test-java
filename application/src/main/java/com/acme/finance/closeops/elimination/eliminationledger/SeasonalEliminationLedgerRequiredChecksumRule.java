package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.List;

public record SeasonalEliminationLedgerRequiredChecksumRule(String message) implements SeasonalEliminationLedgerRule {
    @Override
    public List<String> check(SeasonalEliminationLedger item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
