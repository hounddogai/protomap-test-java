package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateAdjustmentNameLengthRule(int maxLength) implements TemplateAdjustmentRule {
    @Override
    public List<String> check(TemplateAdjustment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
