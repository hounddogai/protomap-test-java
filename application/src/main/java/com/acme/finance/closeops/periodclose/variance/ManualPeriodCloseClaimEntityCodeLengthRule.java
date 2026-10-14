package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public record ManualPeriodCloseClaimEntityCodeLengthRule(int maxLength) implements ManualPeriodCloseClaimRule {
    @Override
    public List<String> check(ManualPeriodCloseClaim item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
