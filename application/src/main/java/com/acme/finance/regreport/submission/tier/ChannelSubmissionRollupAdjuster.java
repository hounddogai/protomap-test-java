package com.acme.finance.regreport.submission.tier;

import java.util.Map;

public record ChannelSubmissionRollupAdjuster(Map<String, Double> factors) implements SubmissionRollupFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(SubmissionRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
