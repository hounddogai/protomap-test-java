package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionThresholdLimitRangeRule(int min, int max) implements TieredSubmissionThresholdRule {
    @Override
    public List<String> check(TieredSubmissionThreshold item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
