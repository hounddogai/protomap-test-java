package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualEntryRequiredCodeRule(String message) implements AccrualEntryRule {
    @Override
    public List<String> check(AccrualEntry item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
