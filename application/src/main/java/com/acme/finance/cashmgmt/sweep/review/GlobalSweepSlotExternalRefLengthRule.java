package com.acme.finance.cashmgmt.sweep.review;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepSlotExternalRefLengthRule(int maxLength) implements GlobalSweepSlotRule {
    @Override
    public List<String> check(GlobalSweepSlot item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
