package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateForecastCodePrefixRule(String prefix) implements TemplateForecastRule {
    @Override
    public List<String> check(TemplateForecast item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
