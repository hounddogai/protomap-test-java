package com.acme.finance.regreport.submission.profile;

import java.util.Map;

public record TitleSubmissionProfileAdjuster(Map<String, Double> factors) implements SubmissionProfileModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SubmissionProfile item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
