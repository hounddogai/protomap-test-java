package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSlotTitleLengthRule(int maxLength) implements RollingPolicyBreachSlotRule {
    @Override
    public List<String> check(RollingPolicyBreachSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
