package com.acme.finance.fpna.planversion.variance;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionOverrideRegionLengthRule(int maxLength) implements PlanVersionOverrideRule {
    @Override
    public List<String> check(PlanVersionOverride item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
