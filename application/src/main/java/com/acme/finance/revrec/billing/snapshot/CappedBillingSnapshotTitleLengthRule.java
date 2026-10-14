package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CappedBillingSnapshotTitleLengthRule(int maxLength) implements CappedBillingSnapshotRule {
    @Override
    public List<String> check(CappedBillingSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
