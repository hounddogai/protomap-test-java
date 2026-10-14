package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record TemplateAllocationRequiredCodeRule(String message) implements TemplateAllocationRule {
    @Override
    public List<String> check(TemplateAllocation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
