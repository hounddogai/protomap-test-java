package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionThresholdRegionLengthRule(int maxLength) implements TieredSubmissionThresholdRule {
    @Override
    public List<String> check(TieredSubmissionThreshold item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
