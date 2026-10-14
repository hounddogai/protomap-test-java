package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateOverrideRequiredTitleRule(String message) implements PendingTemplateOverrideRule {
    @Override
    public List<String> check(PendingTemplateOverride item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
