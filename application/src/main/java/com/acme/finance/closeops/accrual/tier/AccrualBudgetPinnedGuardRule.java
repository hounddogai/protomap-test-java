package com.acme.finance.closeops.accrual.tier;

import java.util.ArrayList;
import java.util.List;

public record AccrualBudgetPinnedGuardRule(int limit) implements AccrualBudgetRule {
    @Override
    public List<String> check(AccrualBudget item) {
        if (item.isPinned() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while pinned", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
