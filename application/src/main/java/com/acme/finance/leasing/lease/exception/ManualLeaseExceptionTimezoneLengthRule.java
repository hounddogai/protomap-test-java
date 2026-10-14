package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseExceptionTimezoneLengthRule(int maxLength) implements ManualLeaseExceptionRule {
    @Override
    public List<String> check(ManualLeaseException item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
