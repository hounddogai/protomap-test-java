package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCollateralNoticeVersionRangeRule(int min, int max) implements ScheduledCollateralNoticeRule {
    @Override
    public List<String> check(ScheduledCollateralNotice item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
