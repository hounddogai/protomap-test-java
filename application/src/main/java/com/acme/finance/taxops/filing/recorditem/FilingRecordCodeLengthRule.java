package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FilingRecordCodeLengthRule(int maxLength) implements FilingRecordRule {
    @Override
    public List<String> check(FilingRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
