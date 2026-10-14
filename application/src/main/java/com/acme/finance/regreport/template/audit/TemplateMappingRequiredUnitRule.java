package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public record TemplateMappingRequiredUnitRule(String message) implements TemplateMappingRule {
    @Override
    public List<String> check(TemplateMapping item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
