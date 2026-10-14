package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record AccrualTemplateRequiredCodeRule(String message) implements AccrualTemplateRule {
    @Override
    public List<String> check(AccrualTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
