package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.ArrayList;
import java.util.List;

public record RollingForecastDraftExternalRefLengthRule(int maxLength) implements RollingForecastDraftRule {
    @Override
    public List<String> check(RollingForecastDraft item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
