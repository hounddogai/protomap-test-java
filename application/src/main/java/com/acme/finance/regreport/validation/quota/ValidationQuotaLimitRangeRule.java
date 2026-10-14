package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;

public record ValidationQuotaLimitRangeRule(int min, int max) implements ValidationQuotaRule {
    @Override
    public List<String> check(ValidationQuota item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
