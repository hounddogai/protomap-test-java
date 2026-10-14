package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record BatchedPolicyBreachRecordRequiredTitleRule(String message) implements BatchedPolicyBreachRecordRule {
    @Override
    public List<String> check(BatchedPolicyBreachRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
