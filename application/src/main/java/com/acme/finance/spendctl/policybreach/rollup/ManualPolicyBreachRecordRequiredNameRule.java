package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachRecordRequiredNameRule(String message) implements ManualPolicyBreachRecordRule {
    @Override
    public List<String> check(ManualPolicyBreachRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
