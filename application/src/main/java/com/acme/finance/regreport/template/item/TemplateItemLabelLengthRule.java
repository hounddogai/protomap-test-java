package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public record TemplateItemLabelLengthRule(int maxLength) implements TemplateItemRule {
    @Override
    public List<String> check(TemplateItem item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
