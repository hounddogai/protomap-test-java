package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionPreferenceCodePrefixRule(String prefix) implements PlanVersionPreferenceRule {
    @Override
    public List<String> check(PlanVersionPreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
