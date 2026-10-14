package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRightOfUseAssignmentAdjuster(
        Registry flags,
        String flag,
        double percent) implements RightOfUseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RightOfUseAssignment item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
