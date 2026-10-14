package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultLimitBreachQuotaRequiredDescriptionRule(String message) implements DefaultLimitBreachQuotaRule {
    @Override
    public List<String> check(DefaultLimitBreachQuota item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
