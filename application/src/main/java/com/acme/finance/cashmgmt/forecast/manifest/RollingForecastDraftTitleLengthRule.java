package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastDraftTitleLengthRule(int maxLength) implements RollingForecastDraftRule {
    @Override
    public List<String> check(RollingForecastDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
