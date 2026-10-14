package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.List;

public record AllocationItemRequiredExternalRefRule(String message) implements AllocationItemRule {
    @Override
    public List<String> check(AllocationItem item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
