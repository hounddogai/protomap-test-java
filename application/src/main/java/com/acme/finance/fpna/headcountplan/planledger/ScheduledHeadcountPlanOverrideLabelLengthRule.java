package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanOverrideLabelLengthRule(
        int maxLength) implements ScheduledHeadcountPlanOverrideRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanOverride item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
