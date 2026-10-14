package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachLedgerArchivedGuardRule(double limit) implements PrimaryPolicyBreachLedgerRule {
    @Override
    public List<String> check(PrimaryPolicyBreachLedger item) {
        if (item.isArchived() && item.getRatio() > limit) {
            return new ArrayList<>(List.of(
                    String.format("ratio %s exceeds %s while archived", item.getRatio(), limit)));
        }
        return new ArrayList<>();
    }
}
