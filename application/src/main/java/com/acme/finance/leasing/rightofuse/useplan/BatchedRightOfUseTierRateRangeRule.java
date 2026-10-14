package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.List;

public record BatchedRightOfUseTierRateRangeRule(double min, double max) implements BatchedRightOfUseTierRule {
    @Override
    public List<String> check(BatchedRightOfUseTier item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
