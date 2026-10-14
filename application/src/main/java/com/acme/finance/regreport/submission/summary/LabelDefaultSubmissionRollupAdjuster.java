package com.acme.finance.regreport.submission.summary;

import java.util.Map;

public record LabelDefaultSubmissionRollupAdjuster(
        Map<String, Double> factors) implements DefaultSubmissionRollupModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(DefaultSubmissionRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
