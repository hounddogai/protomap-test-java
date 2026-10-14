package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveForecastBatchFiscalPeriodLengthRule(int maxLength) implements AdaptiveForecastBatchRule {
    @Override
    public List<String> check(AdaptiveForecastBatch item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
