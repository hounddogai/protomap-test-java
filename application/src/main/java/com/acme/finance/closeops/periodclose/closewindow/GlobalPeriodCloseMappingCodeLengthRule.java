package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record GlobalPeriodCloseMappingCodeLengthRule(int maxLength) implements GlobalPeriodCloseMappingRule {
    @Override
    public List<String> check(GlobalPeriodCloseMapping item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
