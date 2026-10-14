package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateExceptionRequiredCodeRule(String message) implements TemplateExceptionRule {
    @Override
    public List<String> check(TemplateException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
