package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateAllocationRequiredNotesRule(String message) implements FallbackTemplateAllocationRule {
    @Override
    public List<String> check(FallbackTemplateAllocation item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
