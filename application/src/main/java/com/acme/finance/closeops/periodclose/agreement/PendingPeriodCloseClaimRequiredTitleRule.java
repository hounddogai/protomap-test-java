package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingPeriodCloseClaimRequiredTitleRule(String message) implements PendingPeriodCloseClaimRule {
    @Override
    public List<String> check(PendingPeriodCloseClaim item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
