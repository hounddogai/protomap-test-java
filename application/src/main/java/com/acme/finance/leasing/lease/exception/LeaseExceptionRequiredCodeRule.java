package com.acme.finance.leasing.lease.exception;

import java.util.ArrayList;
import java.util.List;

public record LeaseExceptionRequiredCodeRule(String message) implements LeaseExceptionRule {
    @Override
    public List<String> check(LeaseException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
