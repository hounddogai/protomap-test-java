package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMappingApprovedGuardRule(int limit) implements PurchaseCardMappingRule {
    @Override
    public List<String> check(PurchaseCardMapping item) {
        if (item.isApproved() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while approved", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
