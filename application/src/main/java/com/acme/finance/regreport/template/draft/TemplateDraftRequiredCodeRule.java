package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public record TemplateDraftRequiredCodeRule(String message) implements TemplateDraftRule {
    @Override
    public List<String> check(TemplateDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
