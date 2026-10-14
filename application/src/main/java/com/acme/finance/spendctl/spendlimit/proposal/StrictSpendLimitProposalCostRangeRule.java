package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record StrictSpendLimitProposalCostRangeRule(double min, double max) implements StrictSpendLimitProposalRule {
    @Override
    public List<String> check(StrictSpendLimitProposal item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
