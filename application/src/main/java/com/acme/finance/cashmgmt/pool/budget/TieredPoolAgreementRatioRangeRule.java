package com.acme.finance.cashmgmt.pool.budget;

import java.util.ArrayList;
import java.util.List;

public record TieredPoolAgreementRatioRangeRule(double min, double max) implements TieredPoolAgreementRule {
    @Override
    public List<String> check(TieredPoolAgreement item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
