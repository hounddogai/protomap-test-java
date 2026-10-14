package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record BatchedPeriodCloseClaimRequiredTitleRule(String message) implements BatchedPeriodCloseClaimRule {
    @Override
    public List<String> check(BatchedPeriodCloseClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
