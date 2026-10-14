package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanPreferenceRequiredSourceRule(
        String message) implements BatchedHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(BatchedHeadcountPlanPreference item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
