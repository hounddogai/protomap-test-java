package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedHeadcountPlanPreferenceCodePrefixRule(
        String prefix) implements BatchedHeadcountPlanPreferenceRule {
    @Override
    public List<String> check(BatchedHeadcountPlanPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
