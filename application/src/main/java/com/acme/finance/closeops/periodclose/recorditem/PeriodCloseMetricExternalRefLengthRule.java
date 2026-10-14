package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseMetricExternalRefLengthRule(int maxLength) implements PeriodCloseMetricRule {
    @Override
    public List<String> check(PeriodCloseMetric item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
