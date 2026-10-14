package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseExceptionExternalRefLengthRule(int maxLength) implements ManualLeaseExceptionRule {
    @Override
    public List<String> check(ManualLeaseException item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
