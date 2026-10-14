package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedPlanVersionItemPrincipalRangeRule(double min, double max) implements CappedPlanVersionItemRule {
    @Override
    public List<String> check(CappedPlanVersionItem item) {
        double value = item.getPrincipal();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("principal %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("principal %s is above %s", value, max));
        }
        return problems;
    }
}
