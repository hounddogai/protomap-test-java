package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationQuotaTenorDaysRangeRule(int min, int max) implements ValidationQuotaRule {
    @Override
    public List<String> check(ValidationQuota item) {
        int value = item.getTenorDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tenor days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tenor days %s is above %s", value, max));
        }
        return problems;
    }
}
