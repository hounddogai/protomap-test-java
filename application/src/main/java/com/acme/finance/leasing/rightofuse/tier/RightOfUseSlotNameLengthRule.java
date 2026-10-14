package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseSlotNameLengthRule(int maxLength) implements RightOfUseSlotRule {
    @Override
    public List<String> check(RightOfUseSlot item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
