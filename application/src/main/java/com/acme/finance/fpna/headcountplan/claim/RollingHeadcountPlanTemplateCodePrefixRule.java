package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingHeadcountPlanTemplateCodePrefixRule(String prefix) implements RollingHeadcountPlanTemplateRule {
    @Override
    public List<String> check(RollingHeadcountPlanTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
