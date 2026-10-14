package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateDraftTitleLengthRule(int maxLength) implements PendingTemplateDraftRule {
    @Override
    public List<String> check(PendingTemplateDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
