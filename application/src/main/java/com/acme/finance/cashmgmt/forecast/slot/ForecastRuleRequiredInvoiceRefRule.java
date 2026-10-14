package com.acme.finance.cashmgmt.forecast.slot;

import java.util.ArrayList;
import java.util.List;

public record ForecastRuleRequiredInvoiceRefRule(String message) implements ForecastRuleRule {
    @Override
    public List<String> check(ForecastRule item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
