package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;

public record WithholdingQuotaEndsAtRangeRule(int min, int max) implements WithholdingQuotaRule {
    @Override
    public List<String> check(WithholdingQuota item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
