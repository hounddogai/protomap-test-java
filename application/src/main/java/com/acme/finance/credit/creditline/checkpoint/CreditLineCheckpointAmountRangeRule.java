package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record CreditLineCheckpointAmountRangeRule(double min, double max) implements CreditLineCheckpointRule {
    @Override
    public List<String> check(CreditLineCheckpoint item) {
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
