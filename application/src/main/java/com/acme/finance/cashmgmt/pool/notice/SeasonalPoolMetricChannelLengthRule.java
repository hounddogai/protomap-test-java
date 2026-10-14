package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPoolMetricChannelLengthRule(int maxLength) implements SeasonalPoolMetricRule {
    @Override
    public List<String> check(SeasonalPoolMetric item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
