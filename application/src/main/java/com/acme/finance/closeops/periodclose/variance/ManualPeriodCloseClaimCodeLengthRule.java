package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseClaimCodeLengthRule(int maxLength) implements ManualPeriodCloseClaimRule {
    @Override
    public List<String> check(ManualPeriodCloseClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
