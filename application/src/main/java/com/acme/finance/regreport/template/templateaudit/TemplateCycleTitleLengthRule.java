package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateCycleTitleLengthRule(int maxLength) implements TemplateCycleRule {
    @Override
    public List<String> check(TemplateCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
