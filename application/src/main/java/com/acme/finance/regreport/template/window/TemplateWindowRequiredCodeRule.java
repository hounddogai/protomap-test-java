package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record TemplateWindowRequiredCodeRule(String message) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
