package com.acme.finance.regreport.template.item;

import java.util.ArrayList;
import java.util.List;

public record TemplateItemRequiredLabelRule(String message) implements TemplateItemRule {
    @Override
    public List<String> check(TemplateItem item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
