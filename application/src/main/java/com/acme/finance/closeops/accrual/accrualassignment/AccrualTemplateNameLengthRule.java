package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.List;

public record AccrualTemplateNameLengthRule(int maxLength) implements AccrualTemplateRule {
    @Override
    public List<String> check(AccrualTemplate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
