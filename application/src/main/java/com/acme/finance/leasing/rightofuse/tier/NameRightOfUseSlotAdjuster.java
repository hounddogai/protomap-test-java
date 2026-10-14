package com.acme.finance.leasing.rightofuse.tier;

import java.util.Map;

public record NameRightOfUseSlotAdjuster(Map<String, Double> factors) implements RightOfUseSlotFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RightOfUseSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
