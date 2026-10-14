package com.acme.finance.leasing.rightofuse.segment;

import java.util.Map;

public record SourceRightOfUseAssignmentAdjuster(Map<String, Double> factors) implements RightOfUseAssignmentModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RightOfUseAssignment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
