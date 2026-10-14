package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public record TemplateTargetRequiredTitleRule(String message) implements TemplateTargetRule {
    @Override
    public List<String> check(TemplateTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
