package com.acme.finance.regreport.submission.submissionrequest;

import java.util.Map;

public record NameSubmissionPreferenceAdjuster(Map<String, Double> factors) implements SubmissionPreferenceAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SubmissionPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
