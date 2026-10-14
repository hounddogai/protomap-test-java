package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record AccrualAllocationCodeLengthRule(int maxLength) implements AccrualAllocationRule {
    @Override
    public List<String> check(AccrualAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
