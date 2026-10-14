package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementBaselineRequiredChannelRule(
        String message) implements CappedRemeasurementBaselineRule {
    @Override
    public List<String> check(CappedRemeasurementBaseline item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
