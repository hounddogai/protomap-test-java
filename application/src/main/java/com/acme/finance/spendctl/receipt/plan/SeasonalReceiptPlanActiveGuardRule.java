package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public record SeasonalReceiptPlanActiveGuardRule(int limit) implements SeasonalReceiptPlanRule {
    @Override
    public List<String> check(SeasonalReceiptPlan item) {
        if (item.isActive() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while active", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
