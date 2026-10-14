package com.acme.finance.credit.limitbreach.breachagreement;

import java.util.ArrayList;
import java.util.List;

public record LenientLimitBreachEstimateRetriesRangeRule(int min, int max) implements LenientLimitBreachEstimateRule {
    @Override
    public List<String> check(LenientLimitBreachEstimate item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
