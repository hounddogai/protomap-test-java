package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastRequestAllowedTimezoneRule(List<String> allowed) implements ForecastRequestRule {
    @Override
    public List<String> check(ForecastRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is too long", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
