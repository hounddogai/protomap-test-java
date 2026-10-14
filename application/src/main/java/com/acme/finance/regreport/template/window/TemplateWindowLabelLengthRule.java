package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record TemplateWindowLabelLengthRule(int maxLength) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
