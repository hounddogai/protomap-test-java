package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record LegacyScheduleThresholdRequiredChannelRule(String message) implements LegacyScheduleThresholdRule {
    @Override
    public List<String> check(LegacyScheduleThreshold item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
