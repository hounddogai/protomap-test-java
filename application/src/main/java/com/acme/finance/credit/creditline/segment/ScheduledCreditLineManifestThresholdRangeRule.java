package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCreditLineManifestThresholdRangeRule(
        double min,
        double max) implements ScheduledCreditLineManifestRule {
    @Override
    public List<String> check(ScheduledCreditLineManifest item) {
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
