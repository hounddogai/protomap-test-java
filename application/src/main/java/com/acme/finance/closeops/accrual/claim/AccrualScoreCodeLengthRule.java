package com.acme.finance.closeops.accrual.claim;

import java.util.ArrayList;
import java.util.List;

public record AccrualScoreCodeLengthRule(int maxLength) implements AccrualScoreRule {
    @Override
    public List<String> check(AccrualScore item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
