package com.acme.finance.leasing.rightofuse.mapping;

import java.util.ArrayList;
import java.util.List;

public record CappedRightOfUseSlotVersionRangeRule(int min, int max) implements CappedRightOfUseSlotRule {
    @Override
    public List<String> check(CappedRightOfUseSlot item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
