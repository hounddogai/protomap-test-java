package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingForecastDraftAllowedTitleRule(List<String> allowed) implements RollingForecastDraftRule {
    @Override
    public List<String> check(RollingForecastDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
