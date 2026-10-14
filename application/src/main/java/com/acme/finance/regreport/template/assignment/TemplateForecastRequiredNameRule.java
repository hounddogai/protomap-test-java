package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateForecastRequiredNameRule(String message) implements TemplateForecastRule {
    @Override
    public List<String> check(TemplateForecast item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
