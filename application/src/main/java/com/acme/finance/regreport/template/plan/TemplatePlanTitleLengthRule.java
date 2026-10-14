package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplatePlanTitleLengthRule(int maxLength) implements TemplatePlanRule {
    @Override
    public List<String> check(TemplatePlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
