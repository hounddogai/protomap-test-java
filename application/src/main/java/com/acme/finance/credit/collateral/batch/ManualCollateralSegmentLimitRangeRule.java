package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.List;

public record ManualCollateralSegmentLimitRangeRule(int min, int max) implements ManualCollateralSegmentRule {
    @Override
    public List<String> check(ManualCollateralSegment item) {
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
