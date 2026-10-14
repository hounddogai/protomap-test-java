package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public record DefaultBillingSnapshotNameLengthRule(int maxLength) implements DefaultBillingSnapshotRule {
    @Override
    public List<String> check(DefaultBillingSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
