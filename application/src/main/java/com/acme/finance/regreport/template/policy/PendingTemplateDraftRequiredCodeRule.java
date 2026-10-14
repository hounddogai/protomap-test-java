package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingTemplateDraftRequiredCodeRule(String message) implements PendingTemplateDraftRule {
    @Override
    public List<String> check(PendingTemplateDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
