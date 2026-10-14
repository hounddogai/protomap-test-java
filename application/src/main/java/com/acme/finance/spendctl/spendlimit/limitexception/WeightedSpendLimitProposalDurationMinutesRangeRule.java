package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitProposalDurationMinutesRangeRule(
        int min,
        int max) implements WeightedSpendLimitProposalRule {
    @Override
    public List<String> check(WeightedSpendLimitProposal item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
