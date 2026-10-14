package com.acme.finance.regreport.submission.window;

import java.util.Map;

public record TitleSubmissionExceptionAdjuster(Map<String, Double> factors) implements SubmissionExceptionAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SubmissionException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
