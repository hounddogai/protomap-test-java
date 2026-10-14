package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardWindowVisibleGuardRule(int limit) implements PurchaseCardWindowRule {
    @Override
    public List<String> check(PurchaseCardWindow item) {
        if (item.isVisible() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while visible", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
