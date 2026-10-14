package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveHeadcountPlanCheckpointCodePrefixRule(
        String prefix) implements AdaptiveHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
