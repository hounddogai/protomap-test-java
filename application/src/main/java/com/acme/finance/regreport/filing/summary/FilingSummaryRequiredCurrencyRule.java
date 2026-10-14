package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.List;

public record FilingSummaryRequiredCurrencyRule(String message) implements FilingSummaryRule {
    @Override
    public List<String> check(FilingSummary item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
