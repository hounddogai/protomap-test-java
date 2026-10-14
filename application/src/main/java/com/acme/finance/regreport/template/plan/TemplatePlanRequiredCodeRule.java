package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplatePlanRequiredCodeRule(String message) implements TemplatePlanRule {
    @Override
    public List<String> check(TemplatePlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
