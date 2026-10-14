package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationMilestoneRequiredCategoryRule(String message) implements AmortizationMilestoneRule {
    @Override
    public List<String> check(AmortizationMilestone item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
