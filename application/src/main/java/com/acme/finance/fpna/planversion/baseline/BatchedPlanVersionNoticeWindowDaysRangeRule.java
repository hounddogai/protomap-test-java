package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionNoticeWindowDaysRangeRule(int min, int max) implements BatchedPlanVersionNoticeRule {
    @Override
    public List<String> check(BatchedPlanVersionNotice item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
