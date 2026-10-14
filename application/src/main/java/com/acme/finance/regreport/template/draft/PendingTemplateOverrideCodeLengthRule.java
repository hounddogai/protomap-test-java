package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateOverrideCodeLengthRule(int maxLength) implements PendingTemplateOverrideRule {
    @Override
    public List<String> check(PendingTemplateOverride item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
