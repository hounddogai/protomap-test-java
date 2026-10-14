package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateExceptionTitleLengthRule(int maxLength) implements TemplateExceptionRule {
    @Override
    public List<String> check(TemplateException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
