package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionTemplateRequiredSummaryRule(String message) implements CashPositionTemplateRule {
    @Override
    public List<String> check(CashPositionTemplate item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
