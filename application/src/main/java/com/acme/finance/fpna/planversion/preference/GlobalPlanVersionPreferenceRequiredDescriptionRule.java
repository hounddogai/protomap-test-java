package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionPreferenceRequiredDescriptionRule(
        String message) implements GlobalPlanVersionPreferenceRule {
    @Override
    public List<String> check(GlobalPlanVersionPreference item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
