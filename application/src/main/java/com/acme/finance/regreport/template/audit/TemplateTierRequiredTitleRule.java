package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public record TemplateTierRequiredTitleRule(String message) implements TemplateTierRule {
    @Override
    public List<String> check(TemplateTier item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
