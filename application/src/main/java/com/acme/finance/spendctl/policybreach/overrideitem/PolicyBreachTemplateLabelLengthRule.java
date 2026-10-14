package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachTemplateLabelLengthRule(int maxLength) implements PolicyBreachTemplateRule {
    @Override
    public List<String> check(PolicyBreachTemplate item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
