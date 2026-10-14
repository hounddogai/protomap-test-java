package com.acme.finance.revrec.schedule.globalschedulebatch;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveScheduleForecastRequiredInvoiceRefRule(String message) implements AdaptiveScheduleForecastRule {
    @Override
    public List<String> check(AdaptiveScheduleForecast item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
