package com.acme.finance.fpna.planversion.preference;

import java.util.ArrayList;
import java.util.List;

public record GlobalPlanVersionPreferenceRequiredExternalRefRule(
        String message) implements GlobalPlanVersionPreferenceRule {
    @Override
    public List<String> check(GlobalPlanVersionPreference item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
