package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRecordWeightRangeRule(double min, double max) implements FallbackCovenantRecordRule {
    @Override
    public List<String> check(FallbackCovenantRecord item) {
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
