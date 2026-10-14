package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDeferralAdjustmentRequiredCategoryRule(
        String message) implements ScheduledDeferralAdjustmentRule {
    @Override
    public List<String> check(ScheduledDeferralAdjustment item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
