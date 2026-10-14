package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record TemplateRequestCodeLengthRule(int maxLength) implements TemplateRequestRule {
    @Override
    public List<String> check(TemplateRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
