package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record StrictPurchaseCardScheduleChecksumLengthRule(int maxLength) implements StrictPurchaseCardScheduleRule {
    @Override
    public List<String> check(StrictPurchaseCardSchedule item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
