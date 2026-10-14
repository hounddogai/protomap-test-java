package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualMilestoneRequiredLabelRule(String message) implements AdaptiveAccrualMilestoneRule {
    @Override
    public List<String> check(AdaptiveAccrualMilestone item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
