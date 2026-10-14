package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public record RenewalExceptionRequiredCodeRule(String message) implements RenewalExceptionRule {
    @Override
    public List<String> check(RenewalException item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
