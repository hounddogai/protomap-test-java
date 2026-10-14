package com.acme.finance.revrec.billing.billingsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyBillingSnapshotTitleLengthRule(int maxLength) implements LegacyBillingSnapshotRule {
    @Override
    public List<String> check(LegacyBillingSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
