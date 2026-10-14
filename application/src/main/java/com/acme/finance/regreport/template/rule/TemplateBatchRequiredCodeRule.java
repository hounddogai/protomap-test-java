package com.acme.finance.regreport.template.rule;

import java.util.ArrayList;
import java.util.List;

public record TemplateBatchRequiredCodeRule(String message) implements TemplateBatchRule {
    @Override
    public List<String> check(TemplateBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
