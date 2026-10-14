package com.acme.finance.cashmgmt.forecast.template;

import java.util.ArrayList;
import java.util.List;

public record ScheduledForecastDraftFiscalPeriodLengthRule(int maxLength) implements ScheduledForecastDraftRule {
    @Override
    public List<String> check(ScheduledForecastDraft item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
