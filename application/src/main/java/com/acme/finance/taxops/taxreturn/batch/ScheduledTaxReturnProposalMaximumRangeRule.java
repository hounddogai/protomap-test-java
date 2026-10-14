package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTaxReturnProposalMaximumRangeRule(
        double min,
        double max) implements ScheduledTaxReturnProposalRule {
    @Override
    public List<String> check(ScheduledTaxReturnProposal item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
