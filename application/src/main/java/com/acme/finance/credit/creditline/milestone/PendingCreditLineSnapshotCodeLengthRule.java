package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSnapshotCodeLengthRule(int maxLength) implements PendingCreditLineSnapshotRule {
    @Override
    public List<String> check(PendingCreditLineSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
