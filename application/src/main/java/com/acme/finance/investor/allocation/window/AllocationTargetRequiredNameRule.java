package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationTargetRequiredNameRule(String message) implements AllocationTargetRule {
    @Override
    public List<String> check(AllocationTarget item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
