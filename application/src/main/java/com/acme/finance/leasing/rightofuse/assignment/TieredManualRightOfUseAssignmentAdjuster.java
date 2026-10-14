package com.acme.finance.leasing.rightofuse.assignment;

import java.util.List;

public record TieredManualRightOfUseAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualRightOfUseAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualRightOfUseAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
