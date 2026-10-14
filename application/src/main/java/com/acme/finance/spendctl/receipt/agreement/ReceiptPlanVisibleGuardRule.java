package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptPlanVisibleGuardRule(int limit) implements ReceiptPlanRule {
    @Override
    public List<String> check(ReceiptPlan item) {
        if (item.isVisible() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while visible", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
