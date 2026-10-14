package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionSchedulePrincipalRangeRule(double min, double max) implements PlanVersionScheduleRule {
    @Override
    public List<String> check(PlanVersionSchedule item) {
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
