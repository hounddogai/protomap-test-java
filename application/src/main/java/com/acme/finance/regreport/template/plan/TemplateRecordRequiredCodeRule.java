package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplateRecordRequiredCodeRule(String message) implements TemplateRecordRule {
    @Override
    public List<String> check(TemplateRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
