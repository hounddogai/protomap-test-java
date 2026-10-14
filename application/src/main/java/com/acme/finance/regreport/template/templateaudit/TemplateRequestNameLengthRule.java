package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateRequestNameLengthRule(int maxLength) implements TemplateRequestRule {
    @Override
    public List<String> check(TemplateRequest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
