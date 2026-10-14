package com.acme.finance.credit.collateral.forecast;

import java.util.ArrayList;
import java.util.List;

public record CollateralExceptionRevisionRangeRule(int min, int max) implements CollateralExceptionRule {
    @Override
    public List<String> check(CollateralException item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
