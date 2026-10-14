package com.acme.finance.credit.limitbreach.metric;

import java.util.ArrayList;
import java.util.List;

public record ManualLimitBreachGroupRequiredOwnerIdRule(String message) implements ManualLimitBreachGroupRule {
    @Override
    public List<String> check(ManualLimitBreachGroup item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
