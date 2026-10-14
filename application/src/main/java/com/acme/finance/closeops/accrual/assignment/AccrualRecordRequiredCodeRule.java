package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record AccrualRecordRequiredCodeRule(String message) implements AccrualRecordRule {
    @Override
    public List<String> check(AccrualRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
