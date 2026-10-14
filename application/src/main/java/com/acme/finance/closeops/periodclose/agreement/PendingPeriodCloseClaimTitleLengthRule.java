package com.acme.finance.closeops.periodclose.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingPeriodCloseClaimTitleLengthRule(int maxLength) implements PendingPeriodCloseClaimRule {
    @Override
    public List<String> check(PendingPeriodCloseClaim item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
