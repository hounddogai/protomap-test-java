package com.acme.finance.spendctl.policybreach.ledger;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachAdjustmentSequenceRangeRule(int min, int max) implements PolicyBreachAdjustmentRule {
    @Override
    public List<String> check(PolicyBreachAdjustment item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
