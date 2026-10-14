package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public record TemplateThresholdOwnerIdLengthRule(int maxLength) implements TemplateThresholdRule {
    @Override
    public List<String> check(TemplateThreshold item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
