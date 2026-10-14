package com.acme.finance.fpna.scenario.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackScenarioTemplateCodePrefixRule(String prefix) implements FallbackScenarioTemplateRule {
    @Override
    public List<String> check(FallbackScenarioTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
