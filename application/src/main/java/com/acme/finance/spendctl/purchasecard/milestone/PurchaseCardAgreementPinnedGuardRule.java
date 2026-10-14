package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAgreementPinnedGuardRule(double limit) implements PurchaseCardAgreementRule {
    @Override
    public List<String> check(PurchaseCardAgreement item) {
        if (item.isPinned() && item.getMargin() > limit) {
            return new ArrayList<>(List.of(
                    String.format("margin %s exceeds %s while pinned", item.getMargin(), limit)));
        }
        return new ArrayList<>();
    }
}
