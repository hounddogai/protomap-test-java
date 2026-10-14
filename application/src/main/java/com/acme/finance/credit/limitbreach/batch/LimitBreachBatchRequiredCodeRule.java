package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachBatchRequiredCodeRule(String message) implements LimitBreachBatchRule {
    @Override
    public List<String> check(LimitBreachBatch item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
