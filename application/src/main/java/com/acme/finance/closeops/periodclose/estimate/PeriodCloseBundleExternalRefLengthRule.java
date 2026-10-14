package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseBundleExternalRefLengthRule(int maxLength) implements PeriodCloseBundleRule {
    @Override
    public List<String> check(PeriodCloseBundle item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
