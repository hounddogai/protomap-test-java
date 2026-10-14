package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyFundTargetCodeLengthRule(int maxLength) implements LegacyFundTargetRule {
    @Override
    public List<String> check(LegacyFundTarget item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
