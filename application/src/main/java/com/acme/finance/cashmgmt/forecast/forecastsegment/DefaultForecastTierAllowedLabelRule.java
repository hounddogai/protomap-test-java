package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultForecastTierAllowedLabelRule(List<String> allowed) implements DefaultForecastTierRule {
    @Override
    public List<String> check(DefaultForecastTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
