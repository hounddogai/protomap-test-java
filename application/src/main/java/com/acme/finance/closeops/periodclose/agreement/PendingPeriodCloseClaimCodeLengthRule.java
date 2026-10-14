package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingPeriodCloseClaimCodeLengthRule(int maxLength) implements PendingPeriodCloseClaimRule {
    @Override
    public List<String> check(PendingPeriodCloseClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
