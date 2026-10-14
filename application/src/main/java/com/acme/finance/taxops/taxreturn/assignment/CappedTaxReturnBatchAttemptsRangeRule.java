package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record CappedTaxReturnBatchAttemptsRangeRule(int min, int max) implements CappedTaxReturnBatchRule {
    @Override
    public List<String> check(CappedTaxReturnBatch item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
