package com.acme.finance.regreport.submission.budget;

import java.util.Map;

public record CategorySubmissionSlotAdjuster(Map<String, Double> factors) implements SubmissionSlotStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(SubmissionSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
