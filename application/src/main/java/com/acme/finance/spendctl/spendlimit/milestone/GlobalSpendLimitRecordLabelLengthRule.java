package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalSpendLimitRecordLabelLengthRule(int maxLength) implements GlobalSpendLimitRecordRule {
    @Override
    public List<String> check(GlobalSpendLimitRecord item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
