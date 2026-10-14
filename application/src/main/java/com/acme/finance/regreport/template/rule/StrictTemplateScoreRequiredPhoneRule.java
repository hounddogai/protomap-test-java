package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record StrictTemplateScoreRequiredPhoneRule(String message) implements StrictTemplateScoreRule {
    @Override
    public List<String> check(StrictTemplateScore item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
