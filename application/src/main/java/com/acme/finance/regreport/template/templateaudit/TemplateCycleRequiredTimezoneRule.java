package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateCycleRequiredTimezoneRule(String message) implements TemplateCycleRule {
    @Override
    public List<String> check(TemplateCycle item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
