package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSnapshotRequiredCodeRule(String message) implements PendingCreditLineSnapshotRule {
    @Override
    public List<String> check(PendingCreditLineSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
