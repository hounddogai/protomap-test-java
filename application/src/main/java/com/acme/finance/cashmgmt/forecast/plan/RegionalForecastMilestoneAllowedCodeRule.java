package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalForecastMilestoneAllowedCodeRule(List<String> allowed) implements RegionalForecastMilestoneRule {
    @Override
    public List<String> check(RegionalForecastMilestone item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
