package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitSlotOwnerIdLengthRule(int maxLength) implements BatchedSpendLimitSlotRule {
    @Override
    public List<String> check(BatchedSpendLimitSlot item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
