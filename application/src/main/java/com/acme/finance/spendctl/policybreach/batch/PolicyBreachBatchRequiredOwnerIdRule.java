package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBatchRequiredOwnerIdRule(String message) implements PolicyBreachBatchRule {
    @Override
    public List<String> check(PolicyBreachBatch item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
