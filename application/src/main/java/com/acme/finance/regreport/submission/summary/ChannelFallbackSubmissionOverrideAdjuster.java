package com.acme.finance.regreport.submission.summary;

import java.util.Map;

public record ChannelFallbackSubmissionOverrideAdjuster(
        Map<String, Double> factors) implements FallbackSubmissionOverrideStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackSubmissionOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
