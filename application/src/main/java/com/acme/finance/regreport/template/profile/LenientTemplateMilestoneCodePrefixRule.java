package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LenientTemplateMilestoneCodePrefixRule(String prefix) implements LenientTemplateMilestoneRule {
    @Override
    public List<String> check(LenientTemplateMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
