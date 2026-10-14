package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record LeaseExceptionTitleLengthRule(int maxLength) implements LeaseExceptionRule {
    @Override
    public List<String> check(LeaseException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
