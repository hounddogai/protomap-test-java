package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateCycleTimezoneLengthRule(int maxLength) implements TemplateCycleRule {
    @Override
    public List<String> check(TemplateCycle item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
