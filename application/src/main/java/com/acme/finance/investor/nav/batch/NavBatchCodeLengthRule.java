package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavBatchCodeLengthRule(int maxLength) implements NavBatchRule {
    @Override
    public List<String> check(NavBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
