package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record BatchedHeadcountPlanPreferenceCodeLengthRule(
        int maxLength) implements BatchedHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(BatchedHeadcountPlanPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
