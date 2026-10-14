package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachProposalAmountRangeRule(
        double min,
        double max) implements ManualLimitBreachProposalRule {
    @Override
    public List<String> check(ManualLimitBreachProposal item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
