package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedDistributionProposalAmountRangeRule(
        double min,
        double max) implements CappedDistributionProposalRule {
    @Override
    public List<String> check(CappedDistributionProposal item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
