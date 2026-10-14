package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record SeasonalRightOfUseAuditWeightRangeRule(double min, double max) implements SeasonalRightOfUseAuditRule {
    @Override
    public List<String> check(SeasonalRightOfUseAudit item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
