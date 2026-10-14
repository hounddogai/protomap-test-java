package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationTemplateNameLengthRule(int maxLength) implements ValidationTemplateRule {
    @Override
    public List<String> check(ValidationTemplate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
