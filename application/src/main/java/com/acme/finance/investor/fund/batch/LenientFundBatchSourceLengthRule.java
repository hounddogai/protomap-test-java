package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientFundBatchSourceLengthRule(int maxLength) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
