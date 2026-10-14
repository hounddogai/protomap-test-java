package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BillingMilestoneValueDateRangeRule(int min, int max) implements BillingMilestoneRule {
    @Override
    public List<String> check(BillingMilestone item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
