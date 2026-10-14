package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseThresholdEntityCodeLengthRule(int maxLength) implements PeriodCloseThresholdRule {
    @Override
    public List<String> check(PeriodCloseThreshold item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
