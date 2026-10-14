package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundTargetLabelLengthRule(int maxLength) implements LegacyFundTargetRule {
    @Override
    public List<String> check(LegacyFundTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
