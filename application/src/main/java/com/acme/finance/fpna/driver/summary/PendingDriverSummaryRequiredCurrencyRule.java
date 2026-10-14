package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverSummaryRequiredCurrencyRule(String message) implements PendingDriverSummaryRule {
    @Override
    public List<String> check(PendingDriverSummary item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
