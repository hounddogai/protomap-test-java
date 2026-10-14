package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachSlotCostCenterLengthRule(int maxLength) implements PolicyBreachSlotRule {
    @Override
    public List<String> check(PolicyBreachSlot item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
