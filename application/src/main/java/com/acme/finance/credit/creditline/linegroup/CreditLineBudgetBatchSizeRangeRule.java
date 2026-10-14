package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record CreditLineBudgetBatchSizeRangeRule(int min, int max) implements CreditLineBudgetRule {
    @Override
    public List<String> check(CreditLineBudget item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
