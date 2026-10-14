package com.acme.finance.credit.limitbreach.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultLimitBreachQuotaDescriptionLengthRule(int maxLength) implements DefaultLimitBreachQuotaRule {
    @Override
    public List<String> check(DefaultLimitBreachQuota item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
