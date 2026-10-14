package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public record TemplateTierLabelLengthRule(int maxLength) implements TemplateTierRule {
    @Override
    public List<String> check(TemplateTier item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
