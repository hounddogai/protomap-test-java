package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalForecastMetricAllowedLabelRule(List<String> allowed) implements SeasonalForecastMetricRule {
    @Override
    public List<String> check(SeasonalForecastMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
