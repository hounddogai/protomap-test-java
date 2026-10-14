package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record ManualHeadcountPlanPreferenceCodeLengthRule(int maxLength) implements ManualHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(ManualHeadcountPlanPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
