package com.acme.finance.closeops.periodclose.allocation;

import java.util.ArrayList;
import java.util.List;

public record PeriodClosePreferenceCodeLengthRule(int maxLength) implements PeriodClosePreferenceRule {
    @Override
    public List<String> check(PeriodClosePreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
