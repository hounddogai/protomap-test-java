package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallBatchTitleLengthRule(int maxLength) implements CapitalCallBatchRule {
    @Override
    public List<String> check(CapitalCallBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
