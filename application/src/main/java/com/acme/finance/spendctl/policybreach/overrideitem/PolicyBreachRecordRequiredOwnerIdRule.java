package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRecordRequiredOwnerIdRule(String message) implements PolicyBreachRecordRule {
    @Override
    public List<String> check(PolicyBreachRecord item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
