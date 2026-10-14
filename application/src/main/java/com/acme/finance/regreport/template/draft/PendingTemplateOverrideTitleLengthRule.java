package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateOverrideTitleLengthRule(int maxLength) implements PendingTemplateOverrideRule {
    @Override
    public List<String> check(PendingTemplateOverride item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
