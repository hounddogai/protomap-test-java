package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCreditLineManifestLimitRangeRule(int min, int max) implements ScheduledCreditLineManifestRule {
    @Override
    public List<String> check(ScheduledCreditLineManifest item) {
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
