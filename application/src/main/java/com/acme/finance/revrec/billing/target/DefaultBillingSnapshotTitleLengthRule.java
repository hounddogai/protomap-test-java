package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record DefaultBillingSnapshotTitleLengthRule(int maxLength) implements DefaultBillingSnapshotRule {
    @Override
    public List<String> check(DefaultBillingSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
