package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavBatchSourceLengthRule(int maxLength) implements NavBatchRule {
    @Override
    public List<String> check(NavBatch item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
