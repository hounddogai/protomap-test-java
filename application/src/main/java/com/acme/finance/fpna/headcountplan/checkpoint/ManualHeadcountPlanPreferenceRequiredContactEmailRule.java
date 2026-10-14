package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualHeadcountPlanPreferenceRequiredContactEmailRule(
        String message) implements ManualHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(ManualHeadcountPlanPreference item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
