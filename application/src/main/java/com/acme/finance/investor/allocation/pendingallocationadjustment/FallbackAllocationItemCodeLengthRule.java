package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackAllocationItemCodeLengthRule(int maxLength) implements FallbackAllocationItemRule {
    @Override
    public List<String> check(FallbackAllocationItem item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
