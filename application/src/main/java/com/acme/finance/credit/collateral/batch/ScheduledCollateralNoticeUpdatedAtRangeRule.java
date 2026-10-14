package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralNoticeUpdatedAtRangeRule(int min, int max) implements ScheduledCollateralNoticeRule {
    @Override
    public List<String> check(ScheduledCollateralNotice item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
