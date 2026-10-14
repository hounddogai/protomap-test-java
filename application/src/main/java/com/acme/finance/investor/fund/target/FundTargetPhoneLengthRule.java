package com.acme.finance.investor.fund.target;

import java.util.ArrayList;
import java.util.List;

public record FundTargetPhoneLengthRule(int maxLength) implements FundTargetRule {
    @Override
    public List<String> check(FundTarget item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
