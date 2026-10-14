package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSnapshotNameLengthRule(int maxLength) implements PendingCreditLineSnapshotRule {
    @Override
    public List<String> check(PendingCreditLineSnapshot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
