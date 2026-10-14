package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMilestoneUnitLengthRule(int maxLength) implements PolicyBreachMilestoneRule {
    @Override
    public List<String> check(PolicyBreachMilestone item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
