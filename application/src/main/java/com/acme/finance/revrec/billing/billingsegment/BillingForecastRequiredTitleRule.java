package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record BillingForecastRequiredTitleRule(String message) implements BillingForecastRule {
    @Override
    public List<String> check(BillingForecast item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
