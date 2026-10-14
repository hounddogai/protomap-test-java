package com.acme.finance.taxops.filing.tier;

import java.util.ArrayList;
import java.util.List;

public record FilingBatchCodeLengthRule(int maxLength) implements FilingBatchRule {
    @Override
    public List<String> check(FilingBatch item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
