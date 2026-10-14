package com.acme.finance.regreport.submission.target;

import java.util.Map;

public record ChannelRollingSubmissionReservationAdjuster(
        Map<String, Double> factors) implements RollingSubmissionReservationStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RollingSubmissionReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
