package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedRemeasurementBaselineAllowedChannelRule(
        List<String> allowed) implements CappedRemeasurementBaselineRule {
    @Override
    public List<String> check(CappedRemeasurementBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is unknown", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
