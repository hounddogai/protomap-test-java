package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardScheduleRequiredNotesRule(String message) implements PrimaryPurchaseCardScheduleRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSchedule item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
