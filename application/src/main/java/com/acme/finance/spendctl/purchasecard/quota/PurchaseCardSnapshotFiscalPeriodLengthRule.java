package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSnapshotFiscalPeriodLengthRule(int maxLength) implements PurchaseCardSnapshotRule {
    @Override
    public List<String> check(PurchaseCardSnapshot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
