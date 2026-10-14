package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledForecastGroupAllowedLocaleRule(List<String> allowed) implements ScheduledForecastGroupRule {
    @Override
    public List<String> check(ScheduledForecastGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is too long", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
