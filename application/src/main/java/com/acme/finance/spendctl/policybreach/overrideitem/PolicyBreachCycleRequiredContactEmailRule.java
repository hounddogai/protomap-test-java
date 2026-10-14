package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachCycleRequiredContactEmailRule(String message) implements PolicyBreachCycleRule {
    @Override
    public List<String> check(PolicyBreachCycle item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
