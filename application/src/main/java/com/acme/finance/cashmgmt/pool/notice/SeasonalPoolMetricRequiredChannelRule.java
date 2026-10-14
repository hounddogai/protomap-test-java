package com.acme.finance.cashmgmt.pool.notice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPoolMetricRequiredChannelRule(String message) implements SeasonalPoolMetricRule {
    @Override
    public List<String> check(SeasonalPoolMetric item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
