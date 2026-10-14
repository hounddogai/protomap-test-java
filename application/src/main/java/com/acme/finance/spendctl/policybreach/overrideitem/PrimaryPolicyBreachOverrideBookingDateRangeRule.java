package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachOverrideBookingDateRangeRule(
        int min,
        int max) implements PrimaryPolicyBreachOverrideRule {
    @Override
    public List<String> check(PrimaryPolicyBreachOverride item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
