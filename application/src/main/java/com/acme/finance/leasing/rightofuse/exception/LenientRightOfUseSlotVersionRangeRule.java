package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseSlotVersionRangeRule(int min, int max) implements LenientRightOfUseSlotRule {
    @Override
    public List<String> check(LenientRightOfUseSlot item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
