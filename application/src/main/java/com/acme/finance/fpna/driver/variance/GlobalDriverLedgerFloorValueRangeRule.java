package com.acme.finance.fpna.driver.variance;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverLedgerFloorValueRangeRule(double min, double max) implements GlobalDriverLedgerRule {
    @Override
    public List<String> check(GlobalDriverLedger item) {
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
