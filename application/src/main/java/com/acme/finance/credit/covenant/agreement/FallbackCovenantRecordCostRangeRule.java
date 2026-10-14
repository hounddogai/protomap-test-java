package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRecordCostRangeRule(double min, double max) implements FallbackCovenantRecordRule {
    @Override
    public List<String> check(FallbackCovenantRecord item) {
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
