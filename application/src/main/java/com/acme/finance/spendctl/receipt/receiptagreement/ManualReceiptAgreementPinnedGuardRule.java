package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ManualReceiptAgreementPinnedGuardRule(double limit) implements ManualReceiptAgreementRule {
    @Override
    public List<String> check(ManualReceiptAgreement item) {
        if (item.isPinned() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while pinned", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
