package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBudgetPinnedGuardRule(int limit) implements ReceiptBudgetRule {
    @Override
    public List<String> check(ReceiptBudget item) {
        if (item.isPinned() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while pinned", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
