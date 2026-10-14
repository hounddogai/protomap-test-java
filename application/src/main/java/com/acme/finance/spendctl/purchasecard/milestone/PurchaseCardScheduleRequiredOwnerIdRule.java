package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardScheduleRequiredOwnerIdRule(String message) implements PurchaseCardScheduleRule {
    @Override
    public List<String> check(PurchaseCardSchedule item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
