package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveExposureAllocationRevisionRangeRule(int min, int max) implements AdaptiveExposureAllocationRule {
    @Override
    public List<String> check(AdaptiveExposureAllocation item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
