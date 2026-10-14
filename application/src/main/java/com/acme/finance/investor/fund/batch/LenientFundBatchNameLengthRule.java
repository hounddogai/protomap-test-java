package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientFundBatchNameLengthRule(int maxLength) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
