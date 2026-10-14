package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingSnapshotCostRangeRule(double min, double max) implements WeightedFilingSnapshotRule {
    @Override
    public List<String> check(WeightedFilingSnapshot item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
