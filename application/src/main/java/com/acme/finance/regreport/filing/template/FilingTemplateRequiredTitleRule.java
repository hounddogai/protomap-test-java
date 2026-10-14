package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;

public record FilingTemplateRequiredTitleRule(String message) implements FilingTemplateRule {
    @Override
    public List<String> check(FilingTemplate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
