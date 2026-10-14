package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingHeadcountPlanOverrideCodePrefixRule(String prefix) implements RollingHeadcountPlanOverrideRule {
    @Override
    public List<String> check(RollingHeadcountPlanOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
