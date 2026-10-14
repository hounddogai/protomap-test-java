package com.acme.finance.regreport.submission.reservation;

import java.util.Map;

public record LabelSubmissionScheduleAdjuster(Map<String, Double> factors) implements SubmissionScheduleFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SubmissionSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
