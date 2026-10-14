package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record RollingHeadcountPlanTemplateQuantityRangeRule(
        int min,
        int max) implements RollingHeadcountPlanTemplateRule {
    @Override
    public List<String> check(RollingHeadcountPlanTemplate item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
