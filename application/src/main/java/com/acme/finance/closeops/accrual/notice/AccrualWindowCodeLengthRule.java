package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public record AccrualWindowCodeLengthRule(int maxLength) implements AccrualWindowRule {
    @Override
    public List<String> check(AccrualWindow item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
