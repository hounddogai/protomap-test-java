package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanQuotaBatchSizeRangeRule(int min, int max) implements HeadcountPlanQuotaRule {
    @Override
    public List<String> check(HeadcountPlanQuota item) {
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
