package com.acme.finance.leasing.rightofuse.draft;

import java.util.Map;

public record TitleRightOfUseMilestoneAdjuster(Map<String, Double> factors) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
