package com.acme.finance.regreport.submission.request;

import java.util.Map;

public record ChannelFallbackSubmissionBatchAdjuster(
        Map<String, Double> factors) implements FallbackSubmissionBatchFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackSubmissionBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
