package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record StrictForecastDraftNotesLengthRule(int maxLength) implements StrictForecastDraftRule {
    @Override
    public List<String> check(StrictForecastDraft item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
