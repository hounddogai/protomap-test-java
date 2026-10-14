package com.acme.finance.leasing.amortization.template;

import java.util.ArrayList;
import java.util.List;

public record AmortizationProfileRetriesRangeRule(int min, int max) implements AmortizationProfileRule {
    @Override
    public List<String> check(AmortizationProfile item) {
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
