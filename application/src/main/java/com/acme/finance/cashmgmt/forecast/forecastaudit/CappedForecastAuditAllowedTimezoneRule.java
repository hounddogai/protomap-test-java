package com.acme.finance.cashmgmt.forecast.forecastaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedForecastAuditAllowedTimezoneRule(List<String> allowed) implements CappedForecastAuditRule {
    @Override
    public List<String> check(CappedForecastAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is missing", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
