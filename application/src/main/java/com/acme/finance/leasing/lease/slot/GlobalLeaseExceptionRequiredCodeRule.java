package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseExceptionRequiredCodeRule(String message) implements GlobalLeaseExceptionRule {
    @Override
    public List<String> check(GlobalLeaseException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
