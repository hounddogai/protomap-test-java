package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientLeaseSlotTitleLengthRule(int maxLength) implements LenientLeaseSlotRule {
    @Override
    public List<String> check(LenientLeaseSlot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
