package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardExceptionArchivedGuardRule(double limit) implements PurchaseCardExceptionRule {
    @Override
    public List<String> check(PurchaseCardException item) {
        if (item.isArchived() && item.getMinimum() > limit) {
            return new ArrayList<>(List.of(
                    String.format("minimum %s exceeds %s while archived", item.getMinimum(), limit)));
        }
        return new ArrayList<>();
    }
}
