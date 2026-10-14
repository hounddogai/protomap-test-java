package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public record TemplateMilestoneRequiredCodeRule(String message) implements TemplateMilestoneRule {
    @Override
    public List<String> check(TemplateMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
