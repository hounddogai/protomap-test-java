package com.acme.finance.taxops.filing.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingRuleRequiredCategoryRule(String message) implements ScheduledFilingRuleRule {
    @Override
    public List<String> check(ScheduledFilingRule item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
