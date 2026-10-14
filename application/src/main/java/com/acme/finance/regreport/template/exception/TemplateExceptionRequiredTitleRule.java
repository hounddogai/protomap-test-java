package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateExceptionRequiredTitleRule(String message) implements TemplateExceptionRule {
    @Override
    public List<String> check(TemplateException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
