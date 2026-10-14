package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveContractSegmentThresholdRangeRule(double min, double max) implements AdaptiveContractSegmentRule {
    @Override
    public List<String> check(AdaptiveContractSegment item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
