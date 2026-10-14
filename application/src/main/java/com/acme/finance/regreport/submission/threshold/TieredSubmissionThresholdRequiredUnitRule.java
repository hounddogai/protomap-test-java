package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record TieredSubmissionThresholdRequiredUnitRule(String message) implements TieredSubmissionThresholdRule {
    @Override
    public List<String> check(TieredSubmissionThreshold item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
