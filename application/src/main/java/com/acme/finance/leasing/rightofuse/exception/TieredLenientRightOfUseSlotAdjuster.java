package com.acme.finance.leasing.rightofuse.exception;

import java.util.List;

public record TieredLenientRightOfUseSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientRightOfUseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientRightOfUseSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
