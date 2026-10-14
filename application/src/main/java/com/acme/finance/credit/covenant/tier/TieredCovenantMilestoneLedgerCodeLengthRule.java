package com.acme.finance.credit.covenant.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredCovenantMilestoneLedgerCodeLengthRule(int maxLength) implements TieredCovenantMilestoneRule {
    @Override
    public List<String> check(TieredCovenantMilestone item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
