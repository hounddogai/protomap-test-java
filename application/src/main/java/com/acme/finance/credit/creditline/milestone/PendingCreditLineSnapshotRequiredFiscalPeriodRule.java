package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineSnapshotRequiredFiscalPeriodRule(
        String message) implements PendingCreditLineSnapshotRule {
    @Override
    public List<String> check(PendingCreditLineSnapshot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
