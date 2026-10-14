package com.acme.finance.leasing.remeasurement.rule;

import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementBaselineChannelLengthRule(int maxLength) implements CappedRemeasurementBaselineRule {
    @Override
    public List<String> check(CappedRemeasurementBaseline item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
