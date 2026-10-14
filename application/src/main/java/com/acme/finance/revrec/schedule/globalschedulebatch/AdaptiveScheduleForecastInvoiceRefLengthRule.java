package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleForecastInvoiceRefLengthRule(int maxLength) implements AdaptiveScheduleForecastRule {
    @Override
    public List<String> check(AdaptiveScheduleForecast item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
