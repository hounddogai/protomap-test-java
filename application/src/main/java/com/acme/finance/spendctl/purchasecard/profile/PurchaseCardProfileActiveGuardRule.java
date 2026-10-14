package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardProfileActiveGuardRule(int limit) implements PurchaseCardProfileRule {
    @Override
    public List<String> check(PurchaseCardProfile item) {
        if (item.isActive() && item.getBatchSize() > limit) {
            return new ArrayList<>(List.of(
                    String.format("batch size %s exceeds %s while active", item.getBatchSize(), limit)));
        }
        return new ArrayList<>();
    }
}
