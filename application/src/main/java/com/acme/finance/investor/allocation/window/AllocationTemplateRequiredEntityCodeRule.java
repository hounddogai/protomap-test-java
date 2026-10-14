package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationTemplateRequiredEntityCodeRule(String message) implements AllocationTemplateRule {
    @Override
    public List<String> check(AllocationTemplate item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
