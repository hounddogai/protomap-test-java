package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record ManualLeaseExceptionRequiredTitleRule(String message) implements ManualLeaseExceptionRule {
    @Override
    public List<String> check(ManualLeaseException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
