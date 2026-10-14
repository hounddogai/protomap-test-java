package com.acme.finance.fpna.planversion.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionOverrideLocaleLengthRule(int maxLength) implements TieredPlanVersionOverrideRule {
    @Override
    public List<String> check(TieredPlanVersionOverride item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
