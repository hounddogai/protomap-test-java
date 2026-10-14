package com.acme.finance.closeops.elimination.ledger;

import java.util.ArrayList;
import java.util.List;

public record EliminationLedgerVisibleGuardRule(double limit) implements EliminationLedgerRule {
    @Override
    public List<String> check(EliminationLedger item) {
        if (item.isVisible() && item.getScore() > limit) {
            return new ArrayList<>(List.of(String.format("score %s exceeds %s while visible", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
