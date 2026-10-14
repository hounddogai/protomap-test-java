package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveTemplateEstimateCodePrefixRule(String prefix) implements AdaptiveTemplateEstimateRule {
    @Override
    public List<String> check(AdaptiveTemplateEstimate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
