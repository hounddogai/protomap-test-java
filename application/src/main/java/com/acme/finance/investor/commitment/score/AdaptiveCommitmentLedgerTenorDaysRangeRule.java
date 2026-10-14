package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentLedgerTenorDaysRangeRule(int min, int max) implements AdaptiveCommitmentLedgerRule {
    @Override
    public List<String> check(AdaptiveCommitmentLedger item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
