package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public record RenewalExceptionRequiredTitleRule(String message) implements RenewalExceptionRule {
    @Override
    public List<String> check(RenewalException item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
