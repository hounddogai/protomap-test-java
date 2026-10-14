package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.List;

public record AmortizationMilestoneRequiredLabelRule(String message) implements AmortizationMilestoneRule {
    @Override
    public List<String> check(AmortizationMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
