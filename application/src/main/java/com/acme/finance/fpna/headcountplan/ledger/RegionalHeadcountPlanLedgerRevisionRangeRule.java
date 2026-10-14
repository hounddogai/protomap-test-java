package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanLedgerRevisionRangeRule(
        int min,
        int max) implements RegionalHeadcountPlanLedgerRule {
    @Override
    public List<String> check(RegionalHeadcountPlanLedger item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
