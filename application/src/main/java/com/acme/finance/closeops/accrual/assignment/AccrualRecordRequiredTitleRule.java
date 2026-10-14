package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public record AccrualRecordRequiredTitleRule(String message) implements AccrualRecordRule {
    @Override
    public List<String> check(AccrualRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
