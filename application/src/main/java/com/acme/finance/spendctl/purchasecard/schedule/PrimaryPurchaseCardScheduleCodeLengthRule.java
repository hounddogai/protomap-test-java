package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPurchaseCardScheduleCodeLengthRule(int maxLength) implements PrimaryPurchaseCardScheduleRule {
    @Override
    public List<String> check(PrimaryPurchaseCardSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
