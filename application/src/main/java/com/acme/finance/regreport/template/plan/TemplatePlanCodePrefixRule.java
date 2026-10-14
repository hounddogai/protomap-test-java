package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplatePlanCodePrefixRule(String prefix) implements TemplatePlanRule {
    @Override
    public List<String> check(TemplatePlan item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
