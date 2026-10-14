package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundBatchTitleLengthRule(int maxLength) implements FundBatchRule {
    @Override
    public List<String> check(FundBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
