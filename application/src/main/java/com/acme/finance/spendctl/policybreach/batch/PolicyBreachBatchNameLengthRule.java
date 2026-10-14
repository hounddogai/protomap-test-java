package com.acme.finance.spendctl.policybreach.batch;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBatchNameLengthRule(int maxLength) implements PolicyBreachBatchRule {
    @Override
    public List<String> check(PolicyBreachBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
