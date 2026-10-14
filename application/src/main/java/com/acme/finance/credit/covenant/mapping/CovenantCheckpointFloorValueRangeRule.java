package com.acme.finance.credit.covenant.mapping;

import java.util.ArrayList;
import java.util.List;

public record CovenantCheckpointFloorValueRangeRule(double min, double max) implements CovenantCheckpointRule {
    @Override
    public List<String> check(CovenantCheckpoint item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
