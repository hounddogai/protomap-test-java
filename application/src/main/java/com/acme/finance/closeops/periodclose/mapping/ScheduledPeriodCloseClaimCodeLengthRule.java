package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPeriodCloseClaimCodeLengthRule(int maxLength) implements ScheduledPeriodCloseClaimRule {
    @Override
    public List<String> check(ScheduledPeriodCloseClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
