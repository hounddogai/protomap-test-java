package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanPreferenceSourceLengthRule(
        int maxLength) implements BatchedHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(BatchedHeadcountPlanPreference item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
