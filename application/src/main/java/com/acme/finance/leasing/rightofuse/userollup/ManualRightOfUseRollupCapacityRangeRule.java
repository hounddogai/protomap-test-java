package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseRollupCapacityRangeRule(int min, int max) implements ManualRightOfUseRollupRule {
    @Override
    public List<String> check(ManualRightOfUseRollup item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
