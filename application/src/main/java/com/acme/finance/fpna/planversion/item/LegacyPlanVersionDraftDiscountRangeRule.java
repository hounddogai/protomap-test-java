package com.acme.finance.fpna.planversion.item;

import java.util.ArrayList;
import java.util.List;

public record LegacyPlanVersionDraftDiscountRangeRule(double min, double max) implements LegacyPlanVersionDraftRule {
    @Override
    public List<String> check(LegacyPlanVersionDraft item) {
        double value = item.getDiscount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("discount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
