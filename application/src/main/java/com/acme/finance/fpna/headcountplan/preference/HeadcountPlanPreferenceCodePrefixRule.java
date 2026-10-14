package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record HeadcountPlanPreferenceCodePrefixRule(String prefix) implements HeadcountPlanPreferenceRule {
    @Override
    public List<String> check(HeadcountPlanPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
