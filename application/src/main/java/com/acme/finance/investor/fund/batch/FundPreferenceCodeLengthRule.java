package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record FundPreferenceCodeLengthRule(int maxLength) implements FundPreferenceRule {
    @Override
    public List<String> check(FundPreference item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
