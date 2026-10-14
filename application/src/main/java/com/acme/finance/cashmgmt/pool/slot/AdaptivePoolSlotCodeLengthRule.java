package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePoolSlotCodeLengthRule(int maxLength) implements AdaptivePoolSlotRule {
    @Override
    public List<String> check(AdaptivePoolSlot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
