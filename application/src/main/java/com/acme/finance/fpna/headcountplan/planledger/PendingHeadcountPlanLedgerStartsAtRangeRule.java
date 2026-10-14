package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanLedgerStartsAtRangeRule(int min, int max) implements PendingHeadcountPlanLedgerRule {
    @Override
    public List<String> check(PendingHeadcountPlanLedger item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
