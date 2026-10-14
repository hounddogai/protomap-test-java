package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record TemplateRollupRequiredCodeRule(String message) implements TemplateRollupRule {
    @Override
    public List<String> check(TemplateRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
