package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record TemplateAllocationRequiredTitleRule(String message) implements TemplateAllocationRule {
    @Override
    public List<String> check(TemplateAllocation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
